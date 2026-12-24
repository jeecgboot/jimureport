package com.jeecg.modules.jmreport.extend;

import com.googlecode.aviator.AviatorEvaluatorInstance;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.AbstractVariadicFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorRuntimeJavaType;
import org.jeecg.modules.jmreport.desreport.express.enhance.IJmExpressCustom;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Map;

/**
 * 自定义报表函数示例：实现 IJmExpressCustom 并注册为 Spring Bean，即可在单元格中使用
 * <pre>
 * =mymonth(J4)                 固定参数函数（继承 AbstractFunction），J4 在明细行中会随行变化
 * =mymonth('#{ds.cdate}')      也可以直接传字段
 * =arr_test('#{ds.payload}')   可变参数函数（继承 AbstractVariadicFunction），返回 参数类型:长度
 * </pre>
 * 注意：字段值是原样替换进表达式的，传 JSON 数组/对象等内容时要加引号，函数内按字符串解析
 *
 * @author scott
 * @since 2026-11-19 【issues/4546】【issues/2886】自定义函数示例
 */
@Component
public class JimuExpressCustomDemo implements IJmExpressCustom {

    @Override
    public void addFunction(AviatorEvaluatorInstance instance) {
        instance.addFunction(new MyMonthFunction());
        instance.addFunction(new ArrTestFunction());
    }

    /**
     * 取日期（yyyy-MM-dd 或 yyyy-MM-dd HH:mm:ss）中的月份，去掉前导 0
     */
    public static class MyMonthFunction extends AbstractFunction {

        @Override
        public AviatorObject call(Map<String, Object> env, AviatorObject arg) {
            String value = FunctionUtils.getStringValue(arg, env);
            if (value == null || value.length() < 7) {
                return AviatorRuntimeJavaType.valueOf(value);
            }
            return AviatorRuntimeJavaType.valueOf(Integer.parseInt(value.substring(5, 7)));
        }

        @Override
        public String getName() {
            return "mymonth";
        }
    }

    /**
     * 返回每个参数的 类型:长度，多个参数用 | 分隔，如 String:23
     */
    public static class ArrTestFunction extends AbstractVariadicFunction {

        @Override
        public AviatorObject variadicCall(Map<String, Object> env, AviatorObject... args) {
            StringBuilder sb = new StringBuilder();
            for (AviatorObject arg : args) {
                Object value = arg.getValue(env);
                String type = value == null ? "null" : value.getClass().getSimpleName();
                int len = value == null ? 0 : (value instanceof Collection ? ((Collection<?>) value).size() : String.valueOf(value).length());
                sb.append(sb.length() > 0 ? "|" : "").append(type).append(':').append(len);
            }
            return AviatorRuntimeJavaType.valueOf(sb.toString());
        }

        @Override
        public String getName() {
            return "arr_test";
        }
    }
}
