package it.uniroma3.tornei_calcio.authentication;

import javax.sql.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class ConfigurazioneSicurezza {
    
    private final DataSource dataSource;

    public ConfigurazioneSicurezza(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    @Bean 
    public UserDetailsService userDetailsService(){
        JdbcUserDetailsManager manager = new JdbcUserDetailsManager(dataSource);
        manager.setUsersByUsernameQuery("SELECT username, password, 1 as enabled FROM Credenziali WHERE username=?");
        manager.setAuthoritiesByUsernameQuery("SELECT username, role FROM Credenziali WHERE username=?");
        return manager;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
protected SecurityFilterChain configure(final HttpSecurity httpSecurity) throws Exception {

    httpSecurity.authorizeHttpRequests(authorize -> {
        // Aggiungi questa riga per permettere a Spring di visualizzare la pagina di errore
        authorize.requestMatchers("/error").permitAll();
        // 1. Rotte pubbliche in GET (Home, registrazione, asset statici ed eventuali rotte pubbliche del torneo)
        authorize.requestMatchers(HttpMethod.GET, "/", "/index", "/css/**", "/images/**", "/favicon.ico", "/authentication/register", "/authentication/login").permitAll();
        
        // Se vuoi che chiunque possa vedere i tornei o le partite senza essere loggato, aggiungile qui:
        authorize.requestMatchers(HttpMethod.GET, "/tornei/**", "/squadre/**", "/commenti/**","/partite/**").permitAll();

        // 2. Rotte pubbliche in POST (Registrazione e Login)
        authorize.requestMatchers(HttpMethod.POST, "/authentication/register", "/authentication/login").permitAll();

        // 3. Rotte protette per l'Admin (Creazione tornei, gestione squadre, ecc.)
        // Nota: Assicurati di importare ADMIN_ROLE corretto dal tuo nuovo model, o usa la stringa diretta se non hai la costante
        authorize.requestMatchers(HttpMethod.GET, "/admin/**").hasAnyAuthority("ADMIN");
        authorize.requestMatchers(HttpMethod.POST, "/admin/**").hasAnyAuthority("ADMIN");


        // 4. Tutto il resto richiede il login (es. l'area utente o l'iscrizione a un torneo)
        authorize.anyRequest().authenticated();
        
    });

    // Il blocco formLogin rimane identico
    httpSecurity.formLogin(form -> {
        form.loginPage("/authentication/login").permitAll();
        form.loginProcessingUrl("/authentication/login");
        form.defaultSuccessUrl("/", true);
        form.failureUrl("/authentication/login?error=true");
    });

    // Il blocco logout rimane identico
    httpSecurity.logout(logout -> {
        logout.logoutUrl("/logout");
        logout.logoutSuccessUrl("/");
        logout.invalidateHttpSession(true);
        logout.deleteCookies("JSESSIONID");
        logout.clearAuthentication(true);
        logout.permitAll();
    });

    return httpSecurity.build();
}
}