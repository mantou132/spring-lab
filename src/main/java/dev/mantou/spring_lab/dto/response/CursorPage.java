package dev.mantou.spring_lab.dto.response;

import java.util.List;

public record CursorPage<T>(List<T> data, Long nextCursor, boolean hasMore) {}
