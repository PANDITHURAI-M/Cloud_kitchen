package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.CountDto;
import com.coherent.kyntra_auth_service.dto.SeparateCreateTenantSetupDto;
import com.coherent.kyntra_auth_service.dto.SeparateTenantSetupUpdateDto;
import com.coherent.kyntra_auth_service.exception.IdNotFoundException;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.model.TenantSetup;
import com.coherent.kyntra_auth_service.model.Tenants;
import com.coherent.kyntra_auth_service.repository.TenantSetupRepository;
import com.coherent.kyntra_auth_service.repository.TenantsRepository;
import com.coherent.kyntra_auth_service.response.BaseResponse;
import com.coherent.kyntra_auth_service.response.CommonResponse;
import com.coherent.kyntra_auth_service.response.PageResponse;
import com.coherent.kyntra_auth_service.service.SeparateTenantSetupService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeparateTenantSetupImpl implements SeparateTenantSetupService {

    private final TenantSetupRepository tenantSetupRepository;

    private final TenantsRepository tenantsRepository;

    public SeparateTenantSetupImpl(TenantSetupRepository tenantSetupRepository, TenantsRepository tenantsRepository) {
        this.tenantSetupRepository = tenantSetupRepository;
        this.tenantsRepository = tenantsRepository;
    }

    @Override
    public ResponseEntity<CommonResponse> createTenantSetup(SeparateCreateTenantSetupDto separateCreateTenantSetupDto) {

        Tenants tenants=tenantsRepository.findById(separateCreateTenantSetupDto.getTenant())
                .orElseThrow(()->new NotFoundException("Tenant id not found"));

        TenantSetup tenantSetup=new TenantSetup();
        tenantSetup.setSetupCode(separateCreateTenantSetupDto.getSetupCode());
        tenantSetup.setSetupDescription(separateCreateTenantSetupDto.getSetupDescription());
        tenantSetup.setValue(separateCreateTenantSetupDto.getValue());
        tenantSetup.setIsActive(true);
        tenantSetup.setTenant(tenants);

        tenantSetupRepository.save(tenantSetup);

        CommonResponse commonResponse=new CommonResponse();

        commonResponse.setMessage(CommonConstants.SUCCESS);
        commonResponse.setStatus(CommonConstants.STATUS_SUCCESS_CODE);
        return ResponseEntity.ok(commonResponse);

    }

    @Override
    public ResponseEntity<CommonResponse> updateTenantSetup(SeparateTenantSetupUpdateDto separateTenantSetupUpdateDto) {


        TenantSetup tenantSetup=tenantSetupRepository.findById(separateTenantSetupUpdateDto.getId())
                .orElseThrow(()->new NotFoundException("tenant setup id not found"));


        tenantSetup.setIsActive(true);
        tenantSetup.setSetupCode(separateTenantSetupUpdateDto.getSetupCode());
        tenantSetup.setSetupDescription(separateTenantSetupUpdateDto.getSetupDescription());
        tenantSetup.setValue(separateTenantSetupUpdateDto.getValue());

        tenantSetupRepository.save(tenantSetup);

        CommonResponse commonResponse=new CommonResponse();
        commonResponse.setStatus(CommonConstants.STATUS_SUCCESS);
        commonResponse.setMessage(CommonConstants.SUCCESS);


    return ResponseEntity.ok(commonResponse);
    }

    @Override
    public BaseResponse<PageResponse<List<SeparateCreateTenantSetupDto>, CountDto>> getall(int page, int size){

        Pageable pageable= PageRequest.of(page-1, size);

        List<SeparateCreateTenantSetupDto> separateCreateTenantSetupDtos=new ArrayList<>();
        Page<TenantSetup> tenantSetups=tenantSetupRepository.findAll(pageable);
        for(TenantSetup tenantSetup:tenantSetups){

            SeparateCreateTenantSetupDto separateCreateTenantSetupDto=new SeparateCreateTenantSetupDto();
            separateCreateTenantSetupDto.setId(tenantSetup.getId());
            separateCreateTenantSetupDto.setSetupCode(tenantSetup.getSetupCode());
            separateCreateTenantSetupDto.setValue(tenantSetup.getValue());
            separateCreateTenantSetupDto.setIsActive(tenantSetup.getIsActive());
            separateCreateTenantSetupDto.setTenant(tenantSetup.getTenant().getId());
            separateCreateTenantSetupDto.setSetupDescription(tenantSetup.getSetupDescription());

            separateCreateTenantSetupDtos.add(separateCreateTenantSetupDto);
        }

        PageResponse<List<SeparateCreateTenantSetupDto>,CountDto> pageResponse=new PageResponse<>();
        pageResponse.setData(separateCreateTenantSetupDtos);
        pageResponse.setPage(tenantSetups.getNumber()+1);
        pageResponse.setTotalPages(tenantSetups.getTotalPages());
        pageResponse.setHasNext(tenantSetups.hasNext());
        pageResponse.setHasPrevious(tenantSetups.hasPrevious());
        pageResponse.setTotalElements(tenantSetups.getTotalElements());

        return new BaseResponse<>(CommonConstants.STATUS_SUCCESS, CommonConstants.SUCCESS,pageResponse);
    }

    @Override
    public ResponseEntity<CommonResponse> deleteTenantSetup(long id) {

        TenantSetup tenantSetup=tenantSetupRepository.findById(id)
                .orElseThrow(()->new IdNotFoundException("Tenant id not found"));

        tenantSetup.setIsActive(false);

        tenantSetupRepository.save(tenantSetup);

        CommonResponse commonResponse=new CommonResponse();
        commonResponse.setStatus(CommonConstants.STATUS_SUCCESS);
        commonResponse.setMessage(CommonConstants.SUCCESS);

        return ResponseEntity.ok(commonResponse);

    }
}
