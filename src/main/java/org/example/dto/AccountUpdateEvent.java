package org.example.dto;

import java.time.Instant;

public record AccountUpdateEvent(String accountNumber,
                                 double balance,
                                 Instant timeStamp) {
}
