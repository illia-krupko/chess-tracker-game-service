package krupkoillia.chesstracker.gameservice.dto;

public record ParsedMove(
        String fen,
        String san,
        String uci
) {}
