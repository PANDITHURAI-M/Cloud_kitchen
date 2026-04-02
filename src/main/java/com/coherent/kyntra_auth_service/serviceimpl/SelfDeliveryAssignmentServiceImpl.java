package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.GetSelfDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.dto.SelfDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.enums.CurrentStatus;
import com.coherent.kyntra_auth_service.enums.DeliveryType;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.model.DeliveryExecutives;
import com.coherent.kyntra_auth_service.model.Orders;
import com.coherent.kyntra_auth_service.model.SelfDeliveryAssignment;
import com.coherent.kyntra_auth_service.repository.DeliveryExecutivesRepository;
import com.coherent.kyntra_auth_service.repository.OrdersRepository;
import com.coherent.kyntra_auth_service.repository.SelfDeliveryAssignmentRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.SelfDeliveryAssignmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SelfDeliveryAssignmentServiceImpl implements SelfDeliveryAssignmentService {


    private final SelfDeliveryAssignmentRepository selfDeliveryAssignmentRepository;
    private final OrdersRepository ordersRepository;
    private final DeliveryExecutivesRepository deliveryExecutivesRepository;

    public SelfDeliveryAssignmentServiceImpl(SelfDeliveryAssignmentRepository selfDeliveryAssignmentRepository, OrdersRepository ordersRepository, DeliveryExecutivesRepository deliveryExecutivesRepository) {
        this.selfDeliveryAssignmentRepository = selfDeliveryAssignmentRepository;
        this.ordersRepository = ordersRepository;
        this.deliveryExecutivesRepository = deliveryExecutivesRepository;
    }

    private static final Logger log = LoggerFactory.getLogger(SelfDeliveryAssignmentServiceImpl.class);

    @Override
    public ResponseEntity<CommonResponse> updateSelfDeliveryAssignment(SelfDeliveryAssignmentDto selfDeliveryAssignmentDto) {

        log.info("Started updating SelfDeliveryAssignment ");
        SelfDeliveryAssignment selfDeliveryAssignment = selfDeliveryAssignmentRepository.findByIdAndIsActiveTrue(selfDeliveryAssignmentDto.getId())
                .orElseThrow(() -> new NotFoundException("SelfDeliveryAssignmentId is not found "));

        Orders orders = ordersRepository.findByIdAndIsActiveTrue(selfDeliveryAssignmentDto.getOrderId())
                .orElseThrow(() -> new NotFoundException("Order is not found "));

        DeliveryExecutives deliveryExecutives = deliveryExecutivesRepository.findByIdAndIsActiveTrue(selfDeliveryAssignmentDto.getDeliveryExecutiveId())
                .orElseThrow(() -> new NotFoundException("delivery executives is not found"));

        selfDeliveryAssignment.setOrderId(orders);
        selfDeliveryAssignment.setDeliveryExecutiveId(deliveryExecutives);
        selfDeliveryAssignment.setCurrentStatus(CurrentStatus.valueOf(selfDeliveryAssignmentDto.getCurrentStatus()));
        selfDeliveryAssignment.setAssignedAt(selfDeliveryAssignmentDto.getAssignedAt());
        selfDeliveryAssignment.setDeliveredAt(selfDeliveryAssignmentDto.getDeliveredAt());
        selfDeliveryAssignment.setDeliveryType(DeliveryType.valueOf(selfDeliveryAssignmentDto.getDeliveryType()));
        selfDeliveryAssignment.setOtpCode(selfDeliveryAssignmentDto.getOtpCode());
        selfDeliveryAssignment.setUpdatedAt(LocalDateTime.now());


        selfDeliveryAssignmentRepository.save(selfDeliveryAssignment);



        log.info("selfDeliveryAssignment successfully updated");

        return  successResponse();
    }

    @Override
    public BaseResponse<GetSelfDeliveryAssignmentDto> getSelfDeliveryAssignment(Long id) {

        log.info("started fetching selfDeliveryAssignment");

        SelfDeliveryAssignment selfDeliveryAssignment = selfDeliveryAssignmentRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("SelfDeliveryAssignment is not found "));

        GetSelfDeliveryAssignmentDto getSelfDeliveryAssignmentDto = gettingDtoFields(selfDeliveryAssignment);
        log.info("Fetching SelfDeliveryAssignment successfully");
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,getSelfDeliveryAssignmentDto);
    }

    @Override
    public BaseResponse<PageResponse<List<GetSelfDeliveryAssignmentDto>, CountDto>> getAllSelfDeliveryAssignment(Integer pageNumber, Integer pageSize, String search) {

        log.info("Started Fetching List of SelfDeliveryAssignment");
        Pageable pageable = PageRequest.of(pageNumber-1,pageSize);

        Page<SelfDeliveryAssignment> selfDeliveryAssignmentPage;
        if (search != null && !search.trim().isEmpty()) {

            selfDeliveryAssignmentPage = selfDeliveryAssignmentRepository.searchSelfDeliveryAssignment(search,pageable);
        }
        else{

            selfDeliveryAssignmentPage =  selfDeliveryAssignmentRepository.findAllByIsActiveTrue(pageable);
        }

        List<GetSelfDeliveryAssignmentDto> getSelfDeliveryAssignmentDtoList = new ArrayList<>();
        if (!selfDeliveryAssignmentPage.getContent().isEmpty()) {
            for (SelfDeliveryAssignment selfDeliveryAssignment : selfDeliveryAssignmentPage.getContent()) {

                GetSelfDeliveryAssignmentDto getSelfDeliveryAssignmentDto = gettingDtoFields(selfDeliveryAssignment);

                getSelfDeliveryAssignmentDtoList.add(getSelfDeliveryAssignmentDto);
            }
        }

        PageResponse<List<GetSelfDeliveryAssignmentDto>,CountDto> pageResponse = new PageResponse<>();

        pageResponse.setData(getSelfDeliveryAssignmentDtoList);
        pageResponse.setPage(selfDeliveryAssignmentPage.getNumber()+1);
        pageResponse.setTotalElements( selfDeliveryAssignmentPage.getTotalElements());
        pageResponse.setTotalPages(selfDeliveryAssignmentPage.getTotalPages());
        pageResponse.setHasNext(selfDeliveryAssignmentPage.hasNext());
        pageResponse.setHasPrevious(selfDeliveryAssignmentPage.hasPrevious());

        log.info("Fetching  List of SelfDeliveryAssignment successfully");
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE, CommonConstants.SUCCESS, pageResponse);
    }


       private GetSelfDeliveryAssignmentDto gettingDtoFields(SelfDeliveryAssignment selfDeliveryAssignment){

           GetSelfDeliveryAssignmentDto getSelfDeliveryAssignmentDto = new GetSelfDeliveryAssignmentDto();

           getSelfDeliveryAssignmentDto.setId(selfDeliveryAssignment.getId());
           getSelfDeliveryAssignmentDto.setOrderId(selfDeliveryAssignment.getOrderId().getId());
           getSelfDeliveryAssignmentDto.setDeliveryExecutiveId(selfDeliveryAssignment.getDeliveryExecutiveId().getId());
           getSelfDeliveryAssignmentDto.setCurrentStatus(selfDeliveryAssignment.getCurrentStatus().name());
           getSelfDeliveryAssignmentDto.setAssignedAt(selfDeliveryAssignment.getAssignedAt());
           getSelfDeliveryAssignmentDto.setDeliveredAt(selfDeliveryAssignment.getDeliveredAt());
           getSelfDeliveryAssignmentDto.setDeliveryType(selfDeliveryAssignment.getDeliveryType().name());
           getSelfDeliveryAssignmentDto.setCreatedAt(selfDeliveryAssignment.getCreatedAt());
           getSelfDeliveryAssignmentDto.setUpdatedAt(selfDeliveryAssignment.getUpdatedAt());
           getSelfDeliveryAssignmentDto.setCreatedBy(selfDeliveryAssignment.getCreatedBy());
           getSelfDeliveryAssignmentDto.setUpdatedBy(selfDeliveryAssignment.getUpdatedBy());
           getSelfDeliveryAssignmentDto.setIsActive(selfDeliveryAssignment.getIsActive());

           return getSelfDeliveryAssignmentDto;
       }

    @Override
    public ResponseEntity<CommonResponse> deleteSelfDeliveryAssignment(Long id) {

        log.info(" started deleting SelfDeliveryAssignment ");

        SelfDeliveryAssignment selfDeliveryAssignment = selfDeliveryAssignmentRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("SelfDeliveryAssignment is not found "));

        selfDeliveryAssignment.setIsActive(Boolean.FALSE);
        selfDeliveryAssignmentRepository.save(selfDeliveryAssignment);



        log.info(" selfDeliveryAssignment successfully deleted ");

        return successResponse();

    }


    private ResponseEntity<CommonResponse> successResponse() {
        CommonResponse response = new CommonResponse();
        response.setStatus(CommonConstants.STATUS_SUCCESS_CODE);
        response.setMessage(CommonConstants.SUCCESS);
        return ResponseEntity.ok(response);
    }

}
