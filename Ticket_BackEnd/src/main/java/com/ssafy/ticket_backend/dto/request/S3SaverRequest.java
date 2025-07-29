package com.ssafy.ticket_backend.dto.request;

import com.ssafy.ticket_backend.model.S3Type;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class S3SaverRequest {

  String key;
  S3Type type;
  Long refId;

}
