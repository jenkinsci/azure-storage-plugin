/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.microsoftopentechnologies.windowsazurestorage.helper;

/**
 * Constants used by the plugin.
 *
 * @author arroyc
 */
public final class Constants {
    public static final String BLOB_STORAGE = "blobstorage";
    public static final String FILE_STORAGE = "filestorage";

    public static boolean isValidStorageType(String storageType) {
        if (storageType != null) {
            return storageType.equals(BLOB_STORAGE) || storageType.equals(FILE_STORAGE);
        } else {
            return false;
        }
    }

    /* Regular expression for valid container name */
    public static final String VAL_CNT_NAME = "^(([a-z\\d]((-(?=[a-z\\d]))|([a-z\\d])){2,62}))$";

    /**
     * Regular expression for valid file share name.
     */
    public static final String VAL_SHARE_NAME = "^[a-z0-9]((-(?=[a-z\\d]))|[a-z0-9]){2,62}$";

    /**
     * Name of the root container.
     *
     * @see <a href="https://docs.microsoft.com/en-us/rest/api/storageservices/working-with-the-root-container">
     *     Working with the Root Container</a>
     */
    public static final String ROOT_CONTAINER = "$root";

    /**
     * Name of the container for static website hosting.
     *
     * @see <a href="https://docs.microsoft.com/en-us/azure/storage/blobs/storage-blob-static-website">
     *     Working with the static website hosting Web Container</a>
     */
    public static final String WEB_CONTAINER = "$web";

    /* Regular expression to match tokens in the format of $TOKEN or ${TOKEN} */
    public static final String TOKEN_FORMAT = "\\$([A-Za-z0-9_]+|\\{[A-Za-z0-9_]+\\})";

    public static final String DEF_BLOB_URL = "https://blob.core.windows.net/";
    public static final String FWD_SLASH = "/";
    public static final String HTTP_PRT = "https://";
    // http Protocol separator
    //CHECKSTYLE:OFF
    public static final String PRT_SEP = "://";
    public static final String LEGACY_STORAGE_CONFIG_FILE =
            "com.microsoftopentechnologies.windowsazurestorage.WAStoragePublisher.xml";
    public static final String HASH_TYPE = "MD5";
    public static final String CREDENTIALS_AJAX_URI = "/descriptor/com.cloudbees.plugins.credentials." +
            "CredentialsSelectHelper/resolver/com.cloudbees.plugins.credentials.CredentialsSelectHelper" +
            "$SystemContextResolver/provider/com.cloudbees.plugins.credentials.SystemCredentialsProvider" +
            "$ProviderImpl/context/jenkins/dialog";
    public static final String PLUGIN_NAME = "AzureJenkinsStorage";
    //CHECKSTYLE:ON

    public static final int HTTP_INTERNAL_SERVER_ERROR = 500;
    public static final int HTTP_NOT_FOUND = 404;

    private Constants() {
        // hide constructor
    }
}
