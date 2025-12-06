package com.lottery.lottery.mapper;

import com.lottery.lottery.dto.responses.AuditLogResponse;
import com.lottery.lottery.entity.AuditLog;
import java.time.Instant;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-06T21:51:38+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class DTOMapperImpl implements DTOMapper {

    @Override
    public AuditLogResponse auditLogToAuditLogResponse(AuditLog auditLog) {
        if ( auditLog == null ) {
            return null;
        }

        AuditLogResponse auditLogResponse = new AuditLogResponse();

        auditLogResponse.setDuration( auditLog.getDuration() );
        auditLogResponse.setEndpoint( auditLog.getEndpoint() );
        auditLogResponse.setId( auditLog.getId() );
        auditLogResponse.setMethod( auditLog.getMethod() );
        auditLogResponse.setStatus( auditLog.getStatus() );
        auditLogResponse.setTimestamp( auditLog.getTimestamp() );

        return auditLogResponse;
    }
}
