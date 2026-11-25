package robotsjava;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ToString
@EqualsAndHashCode
@AllArgsConstructor
public class Robot {
    private final String model;
    private int batteryLevel;

    public void charge() {
        log.info("Charging {}", model);
        batteryLevel = 100;
    }
}
