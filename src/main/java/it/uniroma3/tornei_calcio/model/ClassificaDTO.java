package it.uniroma3.tornei_calcio.model;

public record ClassificaDTO(
    String nomeSquadra,
    int punti,
    int vittorie,
    int pareggi,
    int perse,
    int goalFatti,
    int goalSubiti
) {}