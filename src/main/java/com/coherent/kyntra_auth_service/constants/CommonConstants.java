package com.coherent.kyntra_auth_service.constants;


public class CommonConstants {

    public static final String EXPIRY_TIME = "5 minutes";
    public static final int MIN = 3;
    public static final int FOUR=4;
    public static final int ONE = 1;
    public static final int  STATUS_SUCCESS_CODE = 200;
    public static final String SUCCESS="Success";
    public static final String STATUS_MESSAGE="Customer Register successfully";
    public static final String STATUS_MESSAGE_LOGIN="Customer otp sent successfully";
    public static final int STATUS_SUCCESS_CODE1 = 402;
    public static final int STATUS_SUCCESS = 200;
    public static final int STATUS_NOT_FOUND = 400;
    public static final int LIMIT_EXCEEDED= 402;
    public static final int NOT_ALLOWED = 403;
    public static final int FIXED_DELAY=3000;

    public static final String CHECKING = "Checking";
    public static final String PARENTHESIS = "={}";

    public static final String SUBSCRIPTION="Subscription ";
    public static final String SUBSCRIPTION_MODULE="Subscription Module ";
    public static final String SUBSCRIPTION_PERMISSION="Subscription Permission  ";
    public static final String PERMISSIONS="Permissions  ";
    public static final String PERMISSIONS_ID="Permissions Id ";
    public static final String PERMISSION_GROUPS="Permission Groups ";
    public static final String PERMISSION_GROUPS_ID="Permission Groups Id ";

    public static final String MODULE_ID="Module Id ";
    public static final String MODULE="Module ";
    public static final String SUBSCRIPTION_ID="Subscription Id ";
    public static final String PLAN="Plan ";
    public static final String SUBSCRIPTION_FEATURE="Subscription Feature ";
    public static final String SUBSCRIPTION_MODULE_ID="Subscription module Id ";
    public static final String CLIENT_SUBSCRIPTION="Client Subscription ";


    public static final String USER_ID="User Id ";
    public static final String USER="User ";
    public static final String CLIENT="Client ";
    public static final String CLIENT_ID="Client Id ";
    public static final String CLIENT_ID_HEADER="CLIENT-ID";
    public static final String TENANT_ID="tenant Id ";
    public static final String TENANT_ID_HEADER="TENANT-ID";
    public static final String TENANT="tenant ";
    public static final String USER_ROLE="User Role ";
    public static final String ROLE_ID="Role Id  ";
    public static final String ROLES="Roles ";
    public static final String ROLE_PERMISSION="Role Permission ";
    public static final String ROLE_PERMISSION_ID="Role Permission id ";
    public static final String PERMISSION="Permission ";
    public static final String FEATURE="Feature ";
    public static final String FEATURE_ID="Feature id ";


    public static final String ID="Id ";

    public static final String MUST_NOT_BE_NULL="must not be null !";
    public static final String NO_RECORDS="No Records Found !";
    public static final String NOT_FOUND="is not found ";
    public static final String CANNOT_ACCESS_THIS_API="Cannot access this api ";


    public static final String CREATED=" Created Successfully !";
    public static final String UPDATED=" Updated Successfully !";
    public static final String DELETED=" DELETED Successfully !";

    public static final String CREATE_METHOD_STARTED=" Create Method Started !";
    public static final String CREATE_METHOD_ENDED=" Create Method Ended !";
    public static final String UPDATE_METHOD_STARTED=" Update Method Started !";
    public static final String UPDATE_METHOD_ENDED=" Update Method Ended !";
    public static final String GET_METHOD_STARTED=" Get Method Started !";
    public static final String GET_ALL_METHOD_STARTED=" Get All Method Started !";
    public static final String GET_METHOD_ENDED=" Get Method Ended !";
    public static final String GET_ALL_METHOD_ENDED=" Get All Method Ended !";
    public static final String DELETE_METHOD_STARTED=" Delete Method Started !";
    public static final String DELETE_METHOD_ENDED=" Delete Method Ended !";

    public static final String INTERCEPTOR_PRE_HANDLE_STARTED="Interceptor Pre Handle Method Started...";
    public static final String INTERCEPTOR_PRE_HANDLE_ENDED ="Interceptor Pre Handle Method Ended...";

    public static final String HANDLER_NOT_FOUND="Handler not found for : ";

    public static final String MISSING_IN_HEADER="Missing in the Request Header";
    public static final String MISSING_IN_CONTEXT="Missing in the Security Context ";
    public static final String LOGIN_API="/auth/login";
    public static final String CLIENT_SIGNUP="api/v1/clients/signup";
    public static final String API_PATH_AND_METHOD="Api Path And Method ";
    public static final String API_FEATURE="Api Feature ";

    public static final String FEATURE_CODE_DOES_NOT_SUPPORT="Feature Code Doesn't support";
    public static final String FEATURE_NOT_FOUND_FOR="Feature Not Found for ";
    public static final String FEATURE_LIMIT_EXCEEDED="Feature Limit Exceeded";
    public static final String PURCHASE_NEEDED="Subscription purchase needed";
    public static final String SEASONAL_PROMO_EXCEEDED ="Seasonal Promo Time Exceeded ";
    public static final String CLIENT_CODE = "CLIENT_ADMIN";
    public static final String  ROLE_NOT_FOUND="Role is not found";
    public static  final String  SIGNUP_SUCCESS="sign up successfully";

    public static final String MAX_OUTLETS = "MAX_OUTLETS";
    public static final String ALLOWED_AGGREGATORS = "ALLOWED_AGGREGATORS";
    public static final String FILE_UPLOAD_SIZE = "FILE_UPLOAD_SIZE";
    public static final String SYNC_WINDOW = "SYNC_WINDOW";
    public static final String RESOURCE_BUCKET = "RESOURCE_BUCKET";
    public static final String API_THROTTLE = "API_THROTTLE";
    public static final String WEB_HOOK_URL = "WEB_HOOK_URL";
    public static final String PRINTER_CONFIG = "PRINTER_CONFIG";
    public static final String ORDERS_UNLIMITED = "ORDERS_UNLIMITED";
    public static final String SEASONAL_PROMO = "SEASONAL_PROMO";
    public static final String ROLE = "ROLE_";
    public static final String ADMIN = "Administrator";
    public static final String CACHE = "Cache";
    public static final String API_MASTER = "api_master";
    public static final String CLIENT_FEATURE_SUBSCRIPTION = "client_subscription_master";
    public static final String API_MASTERS = "Cache::api_master";
    public static final String CLIENT_FEATURE_SUBSCRIPTIONS = "Cache::client_subscription_master";



    public static final String STREAM_NAME = "hi-hello-stream";
    public static final String GROUP_NAME = "hi-hello-group";
    public static final String CONSUMER_NAME = "hi-hello-consumer-1";

    public static final Integer CONSUMER_COUNT=5;


    private CommonConstants(){

    }
}
