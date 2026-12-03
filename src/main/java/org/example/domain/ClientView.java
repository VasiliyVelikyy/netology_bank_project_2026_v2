package org.example.domain;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.time.Instant;

@RedisHash("client-view")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ClientView {

    @Id
    private String accountNumber;

    private double balance;

    private String phoneNumber;

    private Instant lastUpdate;
}
