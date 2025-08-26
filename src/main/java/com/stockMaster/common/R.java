package com.stockMaster.common;

import lombok.Data;
import java.util.HashMap;
import java.util.Map;

/**
 * Encapsulates API response data, consistent with frontend interface specifications
 * */
@Data
public class R<T> {

    private Boolean success;

    private String message;

    private T data;

    private Map map = new HashMap();

    public static <T> R<T> success(T object) {
        R<T> r = new R<T>();
        r.data = object;
        r.success = true;
        return r;
    }

    public static <T> R<T> error(String msg) {
        R r = new R();
        r.message = msg;
        r.success = false;
        return r;
    }

    public R<T> add(String key, Object value) {
        this.map.put(key, value);
        return this;
    }

}
