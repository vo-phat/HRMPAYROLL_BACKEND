package HRMPayroll_Backend.controller;

import HRMPayroll_Backend.common.response.ApiResponse;
import HRMPayroll_Backend.common.response.CloudinaryResponse;
import HRMPayroll_Backend.service.CloudinaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/cloudinary")
@RequiredArgsConstructor
public class CloudinaryController {

    private final CloudinaryService cloudinaryService;

    @PostMapping("/upload")
    public ApiResponse<CloudinaryResponse> uploadFile(@RequestParam("file") MultipartFile file) {
        ApiResponse<CloudinaryResponse> apiResponse = new ApiResponse<>();

        apiResponse.setResult(cloudinaryService.uploadFile(file));

        return apiResponse;
    }

    @DeleteMapping("/delete")
    public ApiResponse<CloudinaryResponse> deleteFile(@RequestParam String publicId,
                                                      @RequestParam(defaultValue = "image") String resourceType) {
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setResult(cloudinaryService.deleteFile(publicId, resourceType));

        return apiResponse;
    }
}
