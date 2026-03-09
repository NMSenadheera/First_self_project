package com.naduni.first_self_project;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarksService {
    private final MarksRepository marksRepository;

    public MarksService(MarksRepository marksRepository) {
        this.marksRepository = marksRepository;
    }

    public List<Marks> getAllMarks() {
        return marksRepository.findAll();

    }

    public void insertMarks(Marks marks){

        marksRepository.save(marks);
    }
}
