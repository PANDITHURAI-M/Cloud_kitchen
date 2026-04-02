package com.coherent.kyntra_auth_service.repository;


import com.coherent.kyntra_auth_service.model.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client,Long> {

    Optional<Client> findByIdAndIsDeletedFalse(long id);

    @Query(
            value = "Select * from clients where client_id=:id",
            nativeQuery = true
    )
    Optional<Client> findByClientId(long id);

    Optional<Client> findByIdAndIsDeletedFalse(Long clientId);

    @Query(value = "select * from kyntra_auth.clients where client_name like :search ",
            countQuery = "select count(*) from kyntra_auth.clients where client_name like :search                                                                                                                            ",
            nativeQuery = true
    )
    Page<Client> findBySearch(Pageable pageable, String search);

    @Query(
            value = " select (select count(*) from kyntra_auth.clients ) as clientCount, " +
                    "(select count(*) from kyntra_auth.clients where status =0 ) as activeCount, " +
                    "(select count(*) from kyntra_auth.clients where status=1) as inActiveCount ",
            nativeQuery = true
    )
    Object findCount();


    @Query(
            value = """
        SELECT *
        FROM kyntra_auth.clients t
        WHERE (:status IS NULL OR t.status = :status)
          AND (:search IS NULL OR LOWER(t.client_name) LIKE CONCAT('%', LOWER(:search), '%'))
        """,
            countQuery = """
        SELECT COUNT(*)
        FROM kyntra_auth.clients t
        WHERE (:status IS NULL OR t.status = :status)
          AND (:search IS NULL OR LOWER(t.client_name) LIKE CONCAT('%', LOWER(:search), '%'))
        """,
            nativeQuery = true
    )

    Page<Client> searchUserAndClients(
            @Param("status") Short status,
            @Param("search") String search,
            Pageable pageable
    );


    @Query(
            value = """
        SELECT *
        FROM kyntra_auth.clients t
        WHERE (:status IS NULL OR t.status = :status)
          AND (:search IS NULL OR LOWER(t.client_name) LIKE CONCAT('%', LOWER(:search), '%'))
        """,
            countQuery = """
        SELECT COUNT(*)
        FROM kyntra_auth.clients t
        WHERE (:status IS NULL OR t.status = :status)
          AND (:search IS NULL OR LOWER(t.client_name) LIKE CONCAT('%', LOWER(:search), '%'))
        """,
            nativeQuery = true
    )
    List<Client> searchUserAndClientsByList(
            @Param("status") Short status,
            @Param("search") String search
    );

}

