package com.seda.framework.config;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Logger log = LogManager.getLogger(ConfigReader.class);

    //key-value şeklindeki ayarları saklamak ve okumak için sunduğu sınıftır.
    private static Properties properties;

    //Bu blok sınıf ilk kez yüklendiğinde bir kez çalışır.
    // Böylece ayar dosyasını her getProperty() çağrısında tekrar okumayız.
    static {
        try {
            FileInputStream file = new FileInputStream(
                    "src/test/resources/config.properties"
            );

            properties = new Properties();
            properties.load(file);

            file.close();

        } catch (IOException e) {
            throw new RuntimeException(
                    "Config dosyası okunamadı!", e
            );
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static int getIntProperty(String key, int defaultValue) {
        String value = getProperty(key);

        if (value == null || value.isBlank()) {
            log.warn("{} bulunamadı, varsayılan kullanılıyor: {}", key, defaultValue);
            return defaultValue;
        }

            try {
                return Integer.parseInt(value.trim());
            }
            catch (NumberFormatException e) {
                log.warn("{} geçersiz {} varsayılan kullanılıyor: {}", key,value, defaultValue);
                return defaultValue;
            }

        }
    }


