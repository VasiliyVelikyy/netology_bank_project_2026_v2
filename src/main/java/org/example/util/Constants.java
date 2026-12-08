package org.example.util;

public class Constants {
    public static final int TRANSFER_COUNT = 1000;
    public static final int ACCOUNT_COUNT = 1000;

    public static final int BATCH_FOR_FORK_JOIN = 1000;
    public static final int ITERATION_FOR_SPEED_TEST = 1_000_000;
    public static final double BALANCE_THRESHOLD = 100.0;
    public static final String GEN_PREFIX = "GEN_ACC_-";
    public static final String ACC_1 = "ACC001";
    public static final String ACC_2 = "ACC002";
    public static final String HOST = "http://localhost:8082/api";
    public static final String PATH_PHONE_WITH_DELAY = "/phone/delay";
    public static final String PATH_PHONE_WITHOUT_DELAY = "/phone";
    public static final String LIVE_BALANCE = "/ws/clients-balance";
    public static final String CLIENTS_CACHE = "clients";
    public static final String RICH_CLIENT_CACHE = "richClient";
}
