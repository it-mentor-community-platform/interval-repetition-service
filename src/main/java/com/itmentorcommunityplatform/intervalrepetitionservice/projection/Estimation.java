package com.itmentorcommunityplatform.intervalrepetitionservice.projection;

public enum Estimation {

    DONT_REMEMBER(0),
    FRAGMENTARY(2),
    WITH_GAPS(3),
    EXCELLENT(5);

    private final int quality;

    Estimation(int quality) {
        this.quality = quality;
    }

    public int getQuality() {
        return quality;
    }

}
