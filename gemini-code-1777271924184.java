package com.repalette.repository;

import com.repalette.entity.PartnerInquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// DB操作を担うインターフェース
@Repository
public interface PartnerInquiryRepository extends JpaRepository<PartnerInquiry, Long> {
}