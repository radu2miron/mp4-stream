package io.radu2miron.video;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VideoController {
    private final FileSystemResource video;

    public VideoController(@Value("${video.path}") String path) {
        video = new FileSystemResource(path);
    }

    @GetMapping(value = "/api/video", produces = "video/mp4")
    public ResponseEntity<Resource> stream() {
        if (!video.isReadable()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(video);
    }
}
