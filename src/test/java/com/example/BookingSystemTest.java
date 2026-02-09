package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class BookingSystemTest {

    @Mock
    private TimeProvider timeProvider;

    @Mock
    private RoomRepository roomRepository;

    @Mock
    private NotificationService notificationService;

    @Mock
    private Room room;

    private BookingSystem bookingSystem;


    @Test
    void bookingSystemTestHappyCase()
    {
        //Preconditions
        room = new Room("101", "101");

        Mockito.when(timeProvider.getCurrentTime()).thenReturn(LocalDateTime.now());
        Mockito.when(roomRepository.findById("101")).thenReturn(Optional.of(room));

        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        bookingSystem.bookRoom("101", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
    }

    @Test
    void bookingSystemTestUnhappyCaseStartTimeIsNull(){

        //Preconditions

        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookingSystem.bookRoom("101", null, LocalDateTime.now().plusHours(1)));

    }
    @Test
    void bookingSystemTestUnhappyCaseEndTimeIsNull(){

        //Preconditions

        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookingSystem.bookRoom("101", LocalDateTime.now(), null));

    }
    @Test
    void bookingSystemTestUnhappyCaseRoomIsNull(){

        //Preconditions

        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookingSystem.bookRoom(null, LocalDateTime.now(), LocalDateTime.now().plusHours(1)));

    }
    @Test
    void bookingSystemTestUnhappyCaseStartTimeIsBeforeCurrentTime()
    {
        //Preconditions
        room = new Room("101", "101");

        Mockito.when(timeProvider.getCurrentTime()).thenReturn(LocalDateTime.now());

        try{
            bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);
            bookingSystem.bookRoom("101", LocalDateTime.now().plusHours(-1), LocalDateTime.now().plusHours(2));
        } catch (IllegalArgumentException e) {
            Assertions.assertEquals(e.getMessage(), "Kan inte boka tid i dåtid");
        }


    }
    @Test
    void bookingSystemTestUnhappyCaseEndtimeIsBeforeStartTime()
    {
        //Preconditions
        room = new Room("101", "101");

        Mockito.when(timeProvider.getCurrentTime()).thenReturn(LocalDateTime.now());

        try {
            bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);
            bookingSystem.bookRoom("101", LocalDateTime.now().plusHours(2), LocalDateTime.now().plusHours(1));
            //Execution

        } catch (IllegalArgumentException e) {
            Assertions.assertEquals(e.getMessage(), "Sluttid måste vara efter starttid");
        }
    }
    @Test
    void bookingSystemTestUnhappyCaseRoomDoesNotExist()
    {
        //Preconditions

        Mockito.when(timeProvider.getCurrentTime()).thenReturn(LocalDateTime.now());
        Mockito.when(roomRepository.findById("101")).thenReturn(Optional.empty());

        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        Assertions.assertThrows(IllegalArgumentException.class, () ->bookingSystem.bookRoom("101", LocalDateTime.now(), LocalDateTime.now().plusHours(1)));
    }
    @Test
    void bookRoom_roomNotAvailable_returnsFalse_andDoesNotSave() {


        Mockito.when(timeProvider.getCurrentTime()).thenReturn(LocalDateTime.now());

        Room room = Mockito.mock(Room.class);
        Mockito.when(roomRepository.findById("101")).thenReturn(Optional.of(room));
        Mockito.when(room.isAvailable(any(), any())).thenReturn(false);

        BookingSystem bookingSystem =
                new BookingSystem(timeProvider, roomRepository, notificationService);


        boolean result = bookingSystem.bookRoom("101", LocalDateTime.now(), LocalDateTime.now().plusHours(1));


        Assertions.assertFalse(true);

    }
    @Test
    void bookRoom_roomAvailable_returnsTrue_andSaves() {


        Mockito.when(timeProvider.getCurrentTime()).thenReturn(LocalDateTime.now());

        Room room = Mockito.mock(Room.class);
        Mockito.when(roomRepository.findById("101")).thenReturn(Optional.of(room));
        Mockito.when(room.isAvailable(any(), any())).thenReturn(true);

        BookingSystem bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);


        boolean result = bookingSystem.bookRoom("101", LocalDateTime.now(), LocalDateTime.now().plusHours(1));


        Assertions.assertFalse(result);
    }
    @Test
    void getAvailableRooms_startTimeIsNull_throwsException() {
        try {
            BookingSystem bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);
            bookingSystem.getAvailableRooms(null, LocalDateTime.now().plusHours(1));
        }catch (IllegalArgumentException e) {
            Assertions.assertEquals(e.getMessage(), "Måste ange både start- och sluttid");
        }
    }
    @Test
    void getAvailableRooms_endTimeIsNull_throwsException() {
        try {
            BookingSystem bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);
            bookingSystem.getAvailableRooms(LocalDateTime.now(), null);
        }catch (IllegalArgumentException e) {
            Assertions.assertEquals(e.getMessage(), "Måste ange både start- och sluttid");
        }
    }
    @Test
    void getAvailableRooms_endBeforeStart_throwsException() {
        try {
            BookingSystem bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);
            bookingSystem.getAvailableRooms(LocalDateTime.now().plusHours(1), LocalDateTime.now());
        }catch (IllegalArgumentException e) {
            Assertions.assertEquals(e.getMessage(), "Sluttid måste vara efter starttid");
        }
    }
    @Test
    void getAvailableRooms_returnsOnlyRoomsThatAreAvailable() {

        Room availableRoom = Mockito.mock(Room.class);
        Room unavailableRoom = Mockito.mock(Room.class);

        Mockito.when(roomRepository.findAll()).thenReturn(List.of(availableRoom, unavailableRoom));
        Mockito.when(availableRoom.isAvailable(LocalDateTime.now(), LocalDateTime.now().plusHours(1))).thenReturn(true);
        Mockito.when(unavailableRoom.isAvailable(LocalDateTime.now(), LocalDateTime.now().plusHours(1))).thenReturn(false);
        BookingSystem bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        List<Room> result = bookingSystem.getAvailableRooms(LocalDateTime.now(), LocalDateTime.now().plusHours(1));

        Assertions.assertTrue(result.contains(availableRoom));
        Assertions.assertFalse(result.contains(unavailableRoom));

    }
}