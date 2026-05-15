package com.example.ss02_bai5.controller;
import com.example.ss02_bai5.model.WishLog;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/v1/genie")
@RequiredArgsConstructor
public class GenieController {

    private static int wishCount = 0;
    private static final int MAX_WISHES = 3;
    private final List<WishLog> history = new ArrayList<>();

    // Hàm kiểm tra giới hạn lượt ước
    private void checkLimit(String type, String detail) {
        if (wishCount >= MAX_WISHES) {
            history.add(new WishLog(type, detail, "REJECTED", "Hết lượt ước"));
            throw new IllegalStateException("Thần đèn đã hết lượt ước!");
        }
    }

    // Điều ước 1: Tạo công việc (POST)
    @PostMapping("/wish/job")
    public Map<String, String> wishJob(@RequestBody Map<String, String> body) {
        String job = body.get("job");
        if (job == null || job.isBlank()) throw new IllegalArgumentException("Chưa nêu tên công việc!");

        checkLimit("POST_JOB", job);

        if (job.contains("không làm")) {
            history.add(new WishLog("POST_JOB", job, "REJECTED", "Vi phạm đạo đức"));
            throw new IllegalStateException("Thần đèn không giúp kẻ lười biếng!");
        }

        wishCount++;
        history.add(new WishLog("POST_JOB", job, "SUCCESS", "Điều ước được chấp thuận"));
        return Map.of("result", "Bùm! Bạn đã có công việc: " + job);
    }

    // Điều ước 2: Đổi tâm trạng (PATCH)
    @PatchMapping("/wish/mood")
    public Map<String, String> wishMood(@RequestBody Map<String, String> body) {
        String mood = body.get("mood");
        checkLimit("PATCH_MOOD", mood);

        wishCount++;
        history.add(new WishLog("PATCH_MOOD", mood, "SUCCESS", "Đã đổi tâm trạng"));
        return Map.of("result", "Tâm trạng hiện tại của bạn là: " + mood);
    }

    // Điều ước 3: Lời khuyên (GET)
    @GetMapping("/wish/advice")
    public Map<String, String> wishAdvice() {
        checkLimit("GET_ADVICE", "N/A");

        wishCount++;
        history.add(new WishLog("GET_ADVICE", "N/A", "SUCCESS", "Đã cho lời khuyên"));
        return Map.of("advice", "Học Java mỗi ngày giúp bạn bớt khổ.");
    }

    // Lấy lịch sử điều ước
    @GetMapping("/history")
    public List<WishLog> getHistory() {
        return history;
    }
}