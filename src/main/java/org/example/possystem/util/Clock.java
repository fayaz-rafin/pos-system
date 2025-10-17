package org.example.possystem.util;

import java.time.Instant;

public class Clock {
    public Clock(){
    }
    public Instant now(){
        return Instant.now();
    }
}
