package com.shashank.timezonejacksondemo.time;

import java.time.ZoneId;

public final class ZoneContext {

    private static final ThreadLocal<ZoneId> HOLDER = new ThreadLocal<>();

    private ZoneContext() {
    }

    public static void setZoneId(ZoneId zoneId) {
        HOLDER.set(zoneId);
    }

    public static ZoneId getZoneId() {
        return HOLDER.get();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
