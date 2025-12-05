package examples;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.xbill.DNS.Name;
import org.xbill.DNS.RRset;
import org.xbill.DNS.Record;
import org.xbill.DNS.SetResponse;
import org.xbill.DNS.TextParseException;
import org.xbill.DNS.Type;
import org.xbill.DNS.Zone;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ZoneFileParseExampleTest {

  private static final String ZONE_FILE_NAME = "zn_test_data/zndemo11.com.zone";

  private static final InputStream ZONE_IS =
    ZoneFileParseExampleTest.class.getClassLoader().getResourceAsStream(ZONE_FILE_NAME);

  @DisplayName("快速开始")
  @Test
  public void quickstart() throws IOException {
    // 获取zone文件流
    InputStream is = ZoneFileParseExampleTest.class.getClassLoader().getResourceAsStream(ZONE_FILE_NAME);

    // 指定主域名 (origin)
    Name name = Name.fromString("zndemo11.com.");
    // 加载 zone
    Zone zone = new Zone(name, is);

    System.out.println(zone.toMasterFile());
    // 输出所有记录
    zone.forEach(record -> {
      System.out.println(record);
    });
  }

  @DisplayName("遍历zone内所有记录")
  @Test
  public void iterateAllRecords() throws IOException {
    Name origin = Name.fromString("zndemo11.com.");
    Zone zone = new Zone(origin, ZONE_IS);
    Iterator<RRset> itr = zone.iterator();
    while (itr.hasNext()) {
      RRset rrset = itr.next();
      List<Record> recordList = rrset.rrs();
      for (Record record : recordList) {
        System.out.println(record);
      }
    }
  }

  @DisplayName("查找某个Name下的Records")
  @Test
  public void findRecords() throws IOException {
    Name origin = Name.fromString("zndemo11.com.");
    Zone zone = new Zone(origin, ZONE_IS);

    Name queryName = Name.fromString("demo1.zndemo11.com.");

    SetResponse queryResponse = zone.findRecords(queryName, Type.CAA);
    log.info("is Success:{}",queryResponse.isSuccessful());
    if (queryResponse.isSuccessful()) {
      System.out.println(queryResponse.answers());
    }
  }
}
