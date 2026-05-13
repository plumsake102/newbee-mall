package com.config;
import com.entity.AdminUserToken;
import com.entity.MallUser;
import org.apache.coyote.Request;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.media.Schema;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestParam;


import java.util.ArrayList;
import java.util.List;
@Configuration
public class Swagger3Config {
    // 1. 替代 Docket 的基本信息配置
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Documentation") // 替代 apiInfo()
                        .version("v1.0")
                        .description("API 文档"));
    }

    // 2. 替代 Docket 的 select() 和 apis() 配置
    // SpringDoc 使用 GroupedOpenApi 来定义扫描范围
    @Bean
    public GroupedOpenApi apiGroup() {
        return GroupedOpenApi.builder()
                .group("com-api") // 组名
                .packagesToScan("com.api") // 替代 RequestHandlerSelectors.basePackage("com.api")
                .pathsToMatch("/**") // 替代 PathSelectors.any()
                // 🌟 注意：忽略参数类型和全局参数的配置方式发生了变化
                .addOperationCustomizer((operation, handlerMethod) -> {
                    // 这里可以添加逻辑来检查并移除特定的参数，以替代 ignoredParameterTypes
                    return operation;
                })
                .addOperationCustomizer((operation, handlerMethod) -> {
                    // 这里可以添加全局 RequestParameters 的逻辑，以替代 globalRequestParameters
                    List<Parameter> globalParams = getGlobalRequestParameters(); // 假设你的方法已适配 SpringDoc
                    if (globalParams != null) {
                        globalParams.forEach(param -> operation.addParametersItem(param));
                    }
                    return operation;
                })
                .build();
    }


    /**
     * 替代 Springfox 的 getGlobalRequesetParameters 方法。
     * 作用：构建全局添加到每个 API 操作中的参数列表 (如 Token)。
     */
    private List<Parameter> getGlobalRequestParameters() {

        // ⚠️ 注意：这里的返回类型是 SpringDoc 的 io.swagger.v3.oas.models.parameters.Parameter
        List<Parameter> parameters = new ArrayList<>();

        // 1. 创建一个新的 Parameter 对象（替代 RequestParameterBuilder）
        Parameter tokenParameter = new Parameter()
                // .name("token")
                .name("token")

                // .description("登录认证token")
                .description("登录认证token")

                // .required(false)
                .required(false)

                // .in(ParameterType.HEADER) 替代
                // 使用 String 格式的参数位置定义
                .in("header")

                // .query(q -> q.model(m -> m.scalarModel(ScalarType.STRING))) 替代
                // 使用 Schema 对象定义数据类型
                .schema(new Schema().type("string"));

        parameters.add(tokenParameter);

        // 如果有其他全局参数，也用同样的方式创建并添加到列表中

        return parameters;
    }
    private  Info apiInfo(){
        return new Info()
                .title("新蜂商城接口文档")
                .description("swagger接口文档")
                .version("3.0");

    }
}
