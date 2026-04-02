package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.exception.FileUploadException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
public class S3Service {

    @Value("${S3_BUCKET_NAME}")
    private String bucket;

    private final S3Client s3Client;

    public S3Service(S3Client s3Client){
        this.s3Client=s3Client;
    }

    public String uploadFile(MultipartFile file,Long clientId){
        String key = "clients/"+clientId+"/logo_"+System.currentTimeMillis()+"_"+file.getOriginalFilename();
        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .contentType(file.getContentType())
                .build();

        try{
            s3Client.putObject(
                    request ,
                    RequestBody.fromInputStream(file.getInputStream(),file.getSize())
            );
        }catch (Exception e ){
            throw new FileUploadException(e.getMessage(),e);
        }
        return getFileUrl(key);
    }

    private String getFileUrl(String key){
        return "https://"+bucket+"s3.amazonaws.com/"+key;
    }
}
