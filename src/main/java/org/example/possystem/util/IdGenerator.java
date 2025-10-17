package org.example.possystem.util;
import java.util.*;

public final class IdGenerator {
    public static String newID(){
        return UUID.randomUUID().toString();
    }
}
