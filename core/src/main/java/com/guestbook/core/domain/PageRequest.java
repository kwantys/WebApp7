package com.guestbook.core.domain;

public class PageRequest {
    private final int page;
    private final int size;
    private final String sortBy;
    private final SortDirection direction;

    public PageRequest(int page, int size, String sortBy, SortDirection direction) {
        this.page = page;
        this.size = size;
        this.sortBy = sortBy != null ? sortBy : "createdAt";
        this.direction = direction != null ? direction : SortDirection.DESC;
    }

    public static PageRequest of(int page, int size) {
        return new PageRequest(page, size, null, null);
    }

    public static PageRequest of(int page, int size, String sortBy, SortDirection direction) {
        return new PageRequest(page, size, sortBy, direction);
    }

    public int getPage() { return page; }
    public int getSize() { return size; }
    public String getSortBy() { return sortBy; }
    public SortDirection getDirection() { return direction; }
    public int getOffset() { return page * size; }

    public enum SortDirection { ASC, DESC }
}
