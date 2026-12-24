package com.jeecg.modules.jmreport.testdb;

import lombok.extern.slf4j.Slf4j;
import org.jeecg.modules.jmreport.common.util.OkConvertUtils;
import org.jeecg.modules.jmreport.desreport.model.JmPage;
import org.jeecg.modules.jmreport.api.data.IDataSetFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author qinfeng
 */
@Slf4j
@Component("testDataJavaBean")
public class TestRpSpringBean implements IDataSetFactory {

    /**
     * 不分页时返回list
     * @param param 参数 包括浏览器地址栏 和 查询条件
     * @return
     */
    @Override
    public List<Map<String, Object>> createData(Map<String, Object> param) {
        log.info(" 自定义javabean，无分页 :" + param);
        List<Map<String, Object>> ls = new ArrayList<>();
        Map<String, Object> obj2 = new HashMap<>();
        obj2.put("name", "张三");
        obj2.put("age", "14");
        ls.add(obj2);

        Map<String, Object> obj3 = new HashMap<>();
        obj3.put("name", "李四");
        obj3.put("age", "15");
        ls.add(obj3);

        Map<String, Object> obj4 = new HashMap<>();
        obj4.put("name", "王五");
        obj4.put("age", "16");
        ls.add(obj4);

        return ls;
    }

    /**
     * 分页时返回 JmPage 并且参数param里会传入pageNo, pageSize
     * 打印全部、或报表用了统计函数（DBSUM 等）又没返回 expData 时，会传 printAll=true、pageNo=1、pageSize=总条数，要求返回全部数据
     * @param param 参数 包括浏览器地址栏 和 查询条件
     * @return
     */
    @Override
    public JmPage createPageData(Map<String, Object> param) {
        log.info(" 自定义javabean，有分页 :" + param);
        int pageNo = OkConvertUtils.getInt(param.get("pageNo"), 1);
        int pageSize = OkConvertUtils.getInt(param.get("pageSize"), 10);

        // 示例数据：23 条，age = 10 + 序号（11~33）
        int total = 23;
        List<Map<String, Object>> ls = new ArrayList<>();
        for (int i = (pageNo - 1) * pageSize + 1; i <= Math.min(pageNo * pageSize, total); i++) {
            Map<String, Object> obj = new HashMap<>();
            obj.put("name", String.format("学生%02d", i));
            obj.put("age", String.valueOf(10 + i));
            obj.put("sex", i % 2 == 0 ? "2" : "1");
            ls.add(obj);
        }

        //以下参数均需设置
        JmPage page = new JmPage();
        page.setPageSize(pageSize);
        page.setTotal(total);
        page.setRecords(ls);
        // 可选：报表里用了 DBSUM/DBMAX/DBMIN/DBAVERAGE 时，可以直接返回按全部数据算好的统计值，就不会再按 printAll 查一次全部数据
        // Map<String, Object> expData = new HashMap<>();
        // expData.put("dbsum", Collections.singletonMap("age", 506));
        // expData.put("dbmax", Collections.singletonMap("age", 33));
        // page.setExpData(expData);
        return page;
    }
}