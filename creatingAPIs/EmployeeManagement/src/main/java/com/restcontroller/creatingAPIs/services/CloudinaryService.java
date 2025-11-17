package com.restcontroller.creatingAPIs.services;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {
private final Cloudinary cloudinary;


    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    public String uploadFile(MultipartFile file, String folder) throws IOException{
        if(file == null || file.isEmpty()){
            return null;
        }
        Map uploadResult = cloudinary.uploader().upload(file.getBytes(),
                ObjectUtils.asMap(
                        "folder",folder,
                        "resource_type", "auto"
                ));
        return (String) uploadResult.get("secure_url");
    }
    public void deleteFile(String publicId) throws  IOException{
        cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());

    }
}
