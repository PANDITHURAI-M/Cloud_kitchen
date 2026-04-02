package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.GetAggregatorDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.dto.UpdateAggregatorDeliveryAssignmentDto;
import com.coherent.kyntra_auth_service.enums.RequestStatus;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.model.AggregatorDeliveryAssignment;
import com.coherent.kyntra_auth_service.model.AggregatorPartners;
import com.coherent.kyntra_auth_service.model.Orders;
import com.coherent.kyntra_auth_service.repository.AggregatorDeliveryAssignmentRepository;
import com.coherent.kyntra_auth_service.repository.AggregatorPartnersRepository;
import com.coherent.kyntra_auth_service.repository.OrdersRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.AggregatorDeliveryAssignmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;



@Service
public class AggregatorDeliveryAssignmentServiceImpl implements AggregatorDeliveryAssignmentService {

    private final AggregatorDeliveryAssignmentRepository aggregatorDeliveryAssignmentRepository;
    private final OrdersRepository ordersRepository;
    private final AggregatorPartnersRepository aggregatorPartnersRepository;


    public AggregatorDeliveryAssignmentServiceImpl(AggregatorDeliveryAssignmentRepository aggregatorDeliveryAssignmentRepository, OrdersRepository ordersRepository, AggregatorPartnersRepository aggregatorPartnersRepository) {
        this.aggregatorDeliveryAssignmentRepository = aggregatorDeliveryAssignmentRepository;
        this.ordersRepository = ordersRepository;
        this.aggregatorPartnersRepository = aggregatorPartnersRepository;
    }

    private final Logger log = LoggerFactory.getLogger(AggregatorDeliveryAssignmentServiceImpl.class);

    @Override
    public ResponseEntity<CommonResponse> updateAggregatorAssignment(UpdateAggregatorDeliveryAssignmentDto updateAggregatorDeliveryAssignmentDto) {

        log.info("Started Updating AggregatorDeliveryAssignment");

        AggregatorDeliveryAssignment aggregatorAssignment = aggregatorDeliveryAssignmentRepository.findByIdAndIsActiveTrue(updateAggregatorDeliveryAssignmentDto.getId())
                .orElseThrow(() -> new NotFoundException("AggregatorDeliveryAssignment is not Found"));

        Orders orders = ordersRepository.findByIdAndIsActiveTrue(updateAggregatorDeliveryAssignmentDto.getOrderId())
                .orElseThrow(() -> new NotFoundException(" Orders is Not Found"));

        AggregatorPartners aggregatorPartners = aggregatorPartnersRepository.findByIdAndIsActiveTrue(updateAggregatorDeliveryAssignmentDto.getAggregatorPartnersId())
                .orElseThrow(() -> new NotFoundException("AggregatorPartners is Not Found"));

        aggregatorAssignment.setOrderId(orders);
        aggregatorAssignment.setAggregatorPartners(aggregatorPartners);
        aggregatorAssignment.setAggregatorOrderId(updateAggregatorDeliveryAssignmentDto.getAggregatorOrderId());
        aggregatorAssignment.setCommissionAmount(updateAggregatorDeliveryAssignmentDto.getCommissionAmount());
        aggregatorAssignment.setRequestStatus(RequestStatus.valueOf(updateAggregatorDeliveryAssignmentDto.getRequestStatus()));
        aggregatorAssignment.setRiderName(updateAggregatorDeliveryAssignmentDto.getRiderName());
        aggregatorAssignment.setTrackingLink(updateAggregatorDeliveryAssignmentDto.getTrackingLink());

        aggregatorDeliveryAssignmentRepository.save(aggregatorAssignment);

        CommonResponse response = new CommonResponse();
        response.setStatus(200);
        response.setMessage("updated AggregatorDeliveryAssignment Successfully");

        log.info("updated AggregatorDeliveryAssignment Successfully");

        return ResponseEntity.ok(response);
    }

    @Override
    public BaseResponse<GetAggregatorDeliveryAssignmentDto> getAggregatorAssignment(Long id) {

        log.info(" Started Fetching aggregatorDeliveryAssignment");

        AggregatorDeliveryAssignment aggregatorDeliveryAssignment = aggregatorDeliveryAssignmentRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("AggregatorDeliveryAssignment is not found"));
        GetAggregatorDeliveryAssignmentDto getAggregatorAssignmentDto = extractAggregatorDeliveryDto(aggregatorDeliveryAssignment);

        log.info("Fetching  aggregatorDeliveryAssignment  successful");
        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS_CODE,CommonConstants.SUCCESS,getAggregatorAssignmentDto);
    }

    @Override
    public BaseResponse<PageResponse<List<GetAggregatorDeliveryAssignmentDto>, CountDto>> getAllAggregatorDeliveryAssignment(Integer pageSize, Integer pageNumber, String search) {

        log.info(" Started Fetching List of AggregatorDeliveryAssignment");

        Pageable pageable = PageRequest.of(pageSize,pageNumber-1);

        Page<AggregatorDeliveryAssignment> assignmentServicePage ;

        if(search!=null && !search.trim().isEmpty()){
             assignmentServicePage = aggregatorDeliveryAssignmentRepository.searchActiveAssignments(search.trim(),pageable);
        }

        else {
            assignmentServicePage = aggregatorDeliveryAssignmentRepository.findAllByAndIsActiveTrue(pageable);
        }

        List<GetAggregatorDeliveryAssignmentDto> getAggregatorAssignmentDtoList = new ArrayList<>();
        if (!assignmentServicePage.getContent().isEmpty()) {
            for (AggregatorDeliveryAssignment aggregatorDeliveryAssignment : assignmentServicePage.getContent()) {
                getAggregatorAssignmentDtoList.add(extractAggregatorDeliveryDto(aggregatorDeliveryAssignment));
            }
        }

        PageResponse<List<GetAggregatorDeliveryAssignmentDto>,CountDto> pageResponse = new PageResponse<>();

        pageResponse.setData(getAggregatorAssignmentDtoList);
        pageResponse.setPage(assignmentServicePage.getNumber()+1);
        pageResponse.setTotalElements(assignmentServicePage.getTotalElements());
        pageResponse.setTotalPages(assignmentServicePage.getTotalPages());
        pageResponse.setHasNext(assignmentServicePage.hasNext());
        pageResponse.setHasPrevious(assignmentServicePage.hasPrevious());

        log.info("fetching AggregatorDeliveryAssignment Successfully");
        return new BaseResponse<>(
                CommonConstants.STATUS_SUCCESS_CODE,
                CommonConstants.SUCCESS,
                pageResponse
        );
    }

    @Override
    public ResponseEntity<CommonResponse> deleteAggregatorDeliveryAssignment(Long id) {

        log.info("Started deleting AggregatorDeliveryAssignment");

        AggregatorDeliveryAssignment aggregatorDeliveryAssignment = aggregatorDeliveryAssignmentRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("AggregatorDeliveryAssignment is not found"));

        aggregatorDeliveryAssignment.setIsActive(Boolean.FALSE);
        aggregatorDeliveryAssignmentRepository.save(aggregatorDeliveryAssignment);

        CommonResponse response = new CommonResponse();
        response.setStatus(CommonConstants.STATUS_SUCCESS);
        response.setMessage("deleted AggregatorDeliveryAssignment Successfully");

        log.info("deleted AggregatorDeliveryAssignment Successfully");

        return ResponseEntity.ok(response);

    }

    private GetAggregatorDeliveryAssignmentDto extractAggregatorDeliveryDto(AggregatorDeliveryAssignment aggregatorDeliveryAssignment){
        GetAggregatorDeliveryAssignmentDto getAggregatorAssignmentDto = new GetAggregatorDeliveryAssignmentDto();

        getAggregatorAssignmentDto.setId(aggregatorDeliveryAssignment.getId());
        getAggregatorAssignmentDto.setOrderId(aggregatorDeliveryAssignment.getOrderId().getId());
        getAggregatorAssignmentDto.setAggregatorPartnersId(aggregatorDeliveryAssignment.getAggregatorPartners().getId());
        getAggregatorAssignmentDto.setAggregatorOrderId(aggregatorDeliveryAssignment.getAggregatorOrderId());
        getAggregatorAssignmentDto.setCommissionAmount(aggregatorDeliveryAssignment.getCommissionAmount());
        getAggregatorAssignmentDto.setRequestStatus(aggregatorDeliveryAssignment.getRequestStatus().name());
        getAggregatorAssignmentDto.setRiderName(aggregatorDeliveryAssignment.getRiderName());
        getAggregatorAssignmentDto.setTrackingLink(aggregatorDeliveryAssignment.getTrackingLink());
        getAggregatorAssignmentDto.setIsActive(aggregatorDeliveryAssignment.getIsActive());
        getAggregatorAssignmentDto.setCreatedAt(aggregatorDeliveryAssignment.getCreatedAt());
        getAggregatorAssignmentDto.setUpdatedAt(aggregatorDeliveryAssignment.getUpdatedAt());
        getAggregatorAssignmentDto.setCreatedBy(aggregatorDeliveryAssignment.getCreatedBy());
        getAggregatorAssignmentDto.setUpdatedBy(aggregatorDeliveryAssignment.getUpdatedBy());

        return getAggregatorAssignmentDto;
    }
}

