package roomescape.service;

import java.util.List;
import org.springframework.stereotype.Service;
import roomescape.exception.NotFoundTimeException;
import roomescape.model.Time;
import roomescape.repository.TimeRepository;

@Service
public class TimeService {
    private final TimeRepository timeRepository;

    public TimeService(TimeRepository timeRepository) {
        this.timeRepository = timeRepository;
    }

    public List<Time> findAll() {
        return timeRepository.selectAll();
    }

    public Time create(String time) {
        return timeRepository.insert(time);
    }

    public void delete(long id) {
        int removed = timeRepository.delete(id);
        if (removed == 0) {
            throw new NotFoundTimeException();
        }
    }
}
