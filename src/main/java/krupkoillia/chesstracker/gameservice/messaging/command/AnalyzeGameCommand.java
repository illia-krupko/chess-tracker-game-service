package krupkoillia.chesstracker.gameservice.messaging.command;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import krupkoillia.chesstracker.gameservice.dto.MoveResponseDto;
import krupkoillia.chesstracker.gameservice.model.enums.Color;
import krupkoillia.chesstracker.gameservice.model.enums.Result;

public record AnalyzeGameCommand(
        UUID analysisId,
        Long userId,
        Long gameId,
        String pgn,
        Color userColor,
        Result result,
        List<MoveResponseDto> moves,
        Instant occurredAt
) {}
