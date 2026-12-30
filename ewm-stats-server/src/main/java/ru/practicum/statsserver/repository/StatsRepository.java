package ru.practicum.statsserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.practicum.dto.ViewStatsDto;
import ru.practicum.statsserver.model.Hit;

import java.time.LocalDateTime;
import java.util.List;

public interface StatsRepository extends JpaRepository<Hit, Long> {

    @Query("select new ru.practicum.dto.ViewStatsDto(h.app, h.uri, count(distinct h.ip)) "
            + "from Hit as h "
            + "where h.timestamp between :start and :end "
            + "group by h.app, h.uri")
    List<ViewStatsDto> findUniqueStats(LocalDateTime start, LocalDateTime end);

    @Query("select new ru.practicum.dto.ViewStatsDto(h.app, h.uri, count(distinct h.ip)) "
            + "from Hit as h "
            + "where h.timestamp between :start and :end "
            + "and h.uri in :uris "
            + "group by h.app, h.uri")
    List<ViewStatsDto> findUniqueStatsByUris(LocalDateTime start, LocalDateTime end, List<String> uris);

    @Query("select new ru.practicum.dto.ViewStatsDto(h.app, h.uri, count(h.ip)) "
            + "from Hit as h "
            + "where h.timestamp between :start and :end "
            + "group by h.app, h.uri")
    List<ViewStatsDto> findAllStats(LocalDateTime start, LocalDateTime end);

    @Query("select new ru.practicum.dto.ViewStatsDto(h.app, h.uri, count(h.ip)) "
            + "from Hit as h "
            + "where h.timestamp between :start and :end "
            + "and h.uri in :uris "
            + "group by h.app, h.uri")
    List<ViewStatsDto> findAllStatsByUris(LocalDateTime start, LocalDateTime end, List<String> uris);
}

