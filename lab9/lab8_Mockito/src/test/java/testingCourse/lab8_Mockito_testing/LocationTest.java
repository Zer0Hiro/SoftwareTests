package testingCourse.lab8_Mockito_testing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import testingCourse.lab8_Mockito.Location;
import testingCourse.lab8_Mockito.LocationPoint;
import testingCourse.lab8_Mockito.LocationService;

@ExtendWith(MockitoExtension.class)
public class LocationTest {

    @Mock
    LocationService locationService;
    Location location;

    @BeforeEach
    public void setUp() {
        location = new Location(locationService);
    }

    @Test
    public void testLocateWithNegativeX() {
        int x = -5;
        int y = 10;
        LocationPoint expectedLocationPoint = new LocationPoint(x,y);

        LocationPoint result = location.locate(x, y);

        assertEquals(5, result.getX());
        assertEquals(10, result.getY());
        Mockito.verify(locationService, Mockito.times(0)).geoLocate(Mockito.any(LocationPoint.class));
    }

    @Test
    public void testLocateWithNegativeY() {
        int x = 5;
        int y = -10;
        LocationPoint expectedLocationPoint = new LocationPoint(x,y);

        LocationPoint result = location.locate(x, y);

        assertEquals(5, result.getX());
        assertEquals(10, result.getY());
        Mockito.verify(locationService, Mockito.times(0)).geoLocate(Mockito.any(LocationPoint.class));
    }

    @Test
    public void testLocateWithPositiveCoordinates() {
        int x = 5;
        int y = 10;
        LocationPoint expectedLocationPoint = new LocationPoint(x,y);

        when(locationService.geoLocate(Mockito.any(LocationPoint.class))).thenReturn(expectedLocationPoint);

        LocationPoint result = location.locate(50, 100);

        assertEquals(5, result.getX());
        assertEquals(10, result.getY());
        Mockito.verify(locationService, Mockito.times(1)).geoLocate(Mockito.any(LocationPoint.class));
    }

    @Test
    public void testLocateWithZeroCoordinates() {
        int x = 0;
        int y = 0;
        LocationPoint expectedLocationPoint = new LocationPoint(100, 200);

        when(locationService.geoLocate(Mockito.any(LocationPoint.class))).thenReturn(expectedLocationPoint);

        LocationPoint result = location.locate(x, y);

        assertEquals(100, result.getX());
        assertEquals(200, result.getY());
        Mockito.verify(locationService, Mockito.times(1)).geoLocate(Mockito.any(LocationPoint.class));
    }

    @Test
    public void testPrintCalculationStatusWithOK() {
        LocationPoint locationPoint = new LocationPoint(5, 10);
        when(locationService.printStatus(locationPoint)).thenReturn("OK");

        location.printCalculationStatus(locationPoint);

        assertEquals(locationPoint, location.GetCheckPoint());
        Mockito.verify(locationService, Mockito.times(1)).printStatus(locationPoint);
    }

    @Test
    public void testPrintCalculationStatusWithNull() {
        LocationPoint locationPoint = new LocationPoint(5, 10);
        when(locationService.printStatus(locationPoint)).thenReturn("null");

        NullPointerException e = assertThrows(NullPointerException.class,
                () -> location.printCalculationStatus(locationPoint));
        assertEquals("null object", e.getMessage());
        Mockito.verify(locationService, Mockito.times(1)).printStatus(locationPoint);
    }
}