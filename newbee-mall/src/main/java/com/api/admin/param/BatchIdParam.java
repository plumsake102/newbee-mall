package com.api.admin.param;
import lombok.Data;
import java.io.Serializable;
@Data
public class BatchIdParam implements Serializable {
    Long[] ids;
}
