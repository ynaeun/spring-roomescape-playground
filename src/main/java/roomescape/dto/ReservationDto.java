package roomescape.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import roomescape.model.Time;

public record ReservationDto(
        @NotBlank(message = "이름을 입력해주세요.")
        String name,
        @NotBlank(message = "날짜를 입력해주세요.")
        String date,
        @NotNull(message = "시간을 입력해주세요.")
        Long time
) {
}
