package robots

import lombok.EqualsAndHashCode
import lombok.ToString
import lombok.extern.slf4j.Slf4j

@Slf4j
@ToString
@EqualsAndHashCode
class Robot(val model: String, var batteryLevel: Int) {
    fun charge() {
        log.info("Charging {}", model)
        batteryLevel = 100
    }
}
