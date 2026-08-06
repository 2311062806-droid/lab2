package vn.edu.crs.courseservice.controller;


import vn.edu.crs.courseservice.dto.CourseDTO;
import vn.edu.crs.courseservice.service.CourseService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {


    private final CourseService courseService;


    /*
     * Lấy danh sách tất cả môn học
     * GET http://localhost:8082/courses
     */
    @GetMapping
    public List<CourseDTO> getAll() {

        return courseService.getAll();

    }



    /*
     * Lấy chi tiết môn học theo id
     * GET http://localhost:8082/courses/1
     */
    @GetMapping("/{id}")
    public CourseDTO getById(
            @PathVariable Long id
    ) {

        return courseService.getById(id);

    }




    /*
     * Thêm môn học mới
     * POST http://localhost:8082/courses
     *
     * Body:
     * {
     *   "tenMonHoc":"Lap trinh Java",
     *   "soTinChi":3,
     *   "soChoToiDa":40
     * }
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseDTO create(
            @Valid @RequestBody CourseDTO dto
    ) {

        return courseService.create(dto);

    }





    /*
     * Cập nhật môn học
     * PUT http://localhost:8082/courses/1
     */
    @PutMapping("/{id}")
    public CourseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody CourseDTO dto
    ) {

        return courseService.update(id, dto);

    }





    /*
     * Xóa môn học
     * DELETE http://localhost:8082/courses/1
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long id
    ) {

        courseService.delete(id);

    }

}