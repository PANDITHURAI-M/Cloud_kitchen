package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.CreateUserRoleDto;
import com.coherent.kyntra_auth_service.dto.GetUserRoleDto;
import com.coherent.kyntra_auth_service.dto.UpdateUserRoleDto;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.UserRoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserRoleController {


     private final UserRoleService userRoleService;


    public UserRoleController( UserRoleService userRoleService) {
        this.userRoleService = userRoleService;
    }


    @PostMapping("/userRole")
    public ResponseEntity<CommonResponse> saveUserRole(@RequestBody CreateUserRoleDto createUserRoleDto){

         return  userRoleService.saveUserRole(createUserRoleDto);
    }

    @PutMapping("/userRole")
    public  ResponseEntity<CommonResponse> updateUserRole(@RequestBody UpdateUserRoleDto updateUserRoleDto){

        return  userRoleService.updateUserRole(updateUserRoleDto);
    }

 @GetMapping("/userRole/{id}")
    public BaseResponse<List<GetUserRoleDto>> getUserRole(@PathVariable Long id ){

        return  userRoleService.getUserRoleByUserId(id);
 }

 @GetMapping("/userRole")
    public BaseResponse<PageResponse<List<GetUserRoleDto>, CountDto>> getAllUserRole(@RequestParam(value = "page",defaultValue = "0")int page,
                                                                                     @RequestParam(value = "size",defaultValue = "5")int size){

        return  userRoleService.getAllUserRole(page, size);
 }

 @DeleteMapping("/userRole/{id}")
    public ResponseEntity<CommonResponse> deleteUserRole(@PathVariable("id") Long id ){

        return  userRoleService.deleteByUserRole(id);
 }


}
