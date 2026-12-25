package roomescape.service;

import java.util.List;
import org.springframework.stereotype.Service;
import roomescape.exception.NotFoundReservationException;
import roomescape.exception.NotFoundTimeException;
import roomescape.model.Reservation;
import roomescape.model.Time;
import roomescape.repository.ReservationRepository;
import roomescape.repository.TimeRepository;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final TimeRepository timeRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              TimeRepository timeRepository) {
        this.reservationRepository = reservationRepository;
        this.timeRepository = timeRepository;
    }

    public List<Reservation> findAll() {
        return reservationRepository.selectAll();
    }

    public Reservation create(String name, String date, Long timeId) {
        Time time = timeRepository.findById(timeId)
                .orElseThrow(NotFoundTimeException::new);
        return reservationRepository.insert(name, date, time);
    }

    public void delete(long id) {
        int removed = reservationRepository.delete(id);
        if (removed == 0) {
            throw new NotFoundReservationException();
        }
    }
}
