package roomescape.dto;

import jakarta.validation.constraints.NotBlank;

public record TimeDto(
        @NotBlank(message = "시간을 입력해주세요.")
        String time
) {
}
