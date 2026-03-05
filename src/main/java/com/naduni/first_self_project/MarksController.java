package com.naduni.first_self_project;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student-marks")
public class MarksController {
    private final MarksService marksService;

    public MarksController(MarksService marksService) {
        this.marksService=marksService;
    }

    @GetMapping
    public List<Marks> getMarks(){
        return marksService.getAllMarks();
    }

    @PostMapping
    public void addNewMark(@RequestBody Marks mark){
        marksService.insertMarks(mark);
    }
}
