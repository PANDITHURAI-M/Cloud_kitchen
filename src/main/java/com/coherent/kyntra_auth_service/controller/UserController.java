package com.coherent.kyntra_auth_service.controller;

import com.coherent.kyntra_auth_service.dto.*;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {


    private final UserService userService;

    public UserController( UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/users")
    public ResponseEntity<CommonResponse>  saveUser(@RequestBody UserSignupDto userSignupDto){
        return  userService.saveUser(userSignupDto);
    }

    @PutMapping("/users")
    public ResponseEntity<CommonResponse> updateUser(@RequestBody UserUpdateDto userUpdateDto){
      return  userService.updateUser(userUpdateDto);
    }

    @GetMapping("/users/{id}")
    public BaseResponse<GetUserDto>  getById(@PathVariable("id") Long id){
        return userService.getById(id);
    }

    @GetMapping("/usersList")
    public BaseResponse<PageResponse<List<ClientAndTenantDto>,CountDto>> getAllList(
            @RequestParam(required = false) Integer pageNumber,
            @RequestParam(required = false) Integer pageSize,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status,
            @RequestParam String type) {



        return userService.getAllList(
                pageNumber,
                pageSize,
                search,
                status,
                type
        );
    }


    @GetMapping("/users")
    public BaseResponse<PageResponse<List<GetUserDto>,CountDto>> getAllUser(@RequestParam Integer pageNumber,
                                                                   @RequestParam Integer pageSize ,
                                                                   @RequestParam(required = false)String search){
        return userService.getAllUser(pageNumber,pageSize,search);
    }

    @DeleteMapping("/users/{id}")
    public  ResponseEntity<CommonResponse> deleteUser(@PathVariable("id") Long id ){
        return userService.deleteUser(id);
    }

    @GetMapping("/demoList")
    public String get(){
        return  "hi";
    }



    @GetMapping("/roleList")
    public BaseResponse<List<RoleDto>> roleList(){

        return  userService.roleList();
    }


    @GetMapping("/clientList")
    public BaseResponse<List<ClientListDto>>  clientList(){

        return  userService.clientList();
    }

    @GetMapping("/tenantList")
    public BaseResponse<List<TenantListDto>> tenantList(){
        return userService.tenantList();
    }



    @GetMapping("/counts")
    public BaseResponse<DashboardCountDto> getDashboardCounts() {
        return userService.getDashboardCounts();
    }

    @PostMapping("/v1/customer/signup")
    public BaseResponse<String>  signUp(@RequestBody CustomerSignUpDto customerSignUpDto){

        return userService.customerSignUp(customerSignUpDto);
    }


    @PostMapping("/hi")
    public BaseResponse<String> sendHi() {
        return userService.sendHi();
    }

    @PostMapping("/hello")
    public BaseResponse<String> sendHello() {

        return   userService.sendHello();

    }
}
