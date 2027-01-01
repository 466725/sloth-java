package unit;

import core.TestGroups;
import core.UnitTestCase;
import utils.ExcelFileReader;

import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class ExcelFileReaderTest extends UnitTestCase {
    @Test(groups = {TestGroups.UNIT, TestGroups.SMOKE, TestGroups.REGRESSION})
    public void readExcel_shouldReturnHeaderAndDataRows() {
        List<List<String>> rows = ExcelFileReader.readExcel("/excel-test-data.xlsx");

        assertThat(rows).hasSize(2);
        assertThat(rows.get(0).get(0)).isEqualTo("location_id");
        assertThat(rows.get(1).get(0)).isEqualTo("1129");
    }

    @Test(groups = {TestGroups.UNIT, TestGroups.SMOKE, TestGroups.REGRESSION})
    public void readAsMaps_shouldReturnRowsMappedByHeader() {
        List<Map<String, String>> rows = ExcelFileReader.readAsMaps("/excel-test-data.xlsx");

        assertThat(rows).hasSize(1);
        Map<String, String> firstRow = rows.get(0);
        assertThat(firstRow.get("location_id")).isEqualTo("1129");
        assertThat(firstRow.get("ticket_code")).isEqualTo("YP");
        assertThat(firstRow.get("Seats")).isEqualTo("174");
    }

    @Test(groups = {TestGroups.UNIT, TestGroups.SMOKE, TestGroups.REGRESSION, TestGroups.QUARANTINE}, expectedExceptions = IllegalStateException.class)
    public void readExcel_shouldThrowForMissingResource() {
        ExcelFileReader.readExcel("/missing-file.xlsx");
    }
}
