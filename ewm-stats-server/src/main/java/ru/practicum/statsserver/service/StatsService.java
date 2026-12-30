package ru.practicum.statsserver.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.practicum.dto.EndpointHitDto;
import ru.practicum.dto.ViewStatsDto;
import ru.practicum.statsserver.model.Hit;
import ru.practicum.statsserver.repository.StatsRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class StatsService {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final StatsRepository repository;

    public StatsService(StatsRepository repository) {
        this.repository = repository;
    }

    public EndpointHitDto saveHit(EndpointHitDto dto) {
        Hit hit = new Hit(dto.getApp(), dto.getUri(), dto.getIp(),
                LocalDateTime.parse(dto.getTimestamp(), FORMATTER));
        dto.setId(repository.save(hit).getId());
        return dto;
    }

    public List<ViewStatsDto> getStats(LocalDateTime start, LocalDateTime end,
                                       List<String> uris, boolean unique) {
        if (end.isBefore(start)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "End date must be after or equal to start date");
        }
        boolean filterByUris = uris != null && !uris.isEmpty();
        if (filterByUris) {
            return unique ? repository.findUniqueStatsByUris(start, end, uris)
                    : repository.findAllStatsByUris(start, end, uris);
        }
        return unique ? repository.findUniqueStats(start, end)
                : repository.findAllStats(start, end);
    }
}

