package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entities.Train;
import org.example.entities.User;
import org.example.util.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class UserBookingService {

    // defining user at global level so that all necessary functions can use it after login
    private User user;

    //To fetch the data which is stored in localDb and store it
    private List<User> userList;

    private static final String USERS_PATH = "app/src/main/resources/users.json";

    //to map the values to the classes/objects
    private ObjectMapper objectMapper = new ObjectMapper();


    public UserBookingService(User user1) throws IOException {
        //we have used throws exception to handle any case in which user is not found
        this.user = user1;
        loadUsers();
        //here plain text is getting mapped with list of users

        //runtime pe jo cheez generaic hoti h usko resolve nhi krpate hm is liye typereference use krte h

        //typeref (jo ki runtime me use hota h) yeh bata rhi h ki <UserEntity> isko resolve karo pehle fir deserialise krna

    }

    //loading al the users from the file and storing it in the userList variable before any operation
    public UserBookingService() throws IOException {
        loadUsers();
    }

    public List<User> loadUsers() throws IOException {
        File users = new File(USERS_PATH);
        return objectMapper.readValue(users, new TypeReference<List<User>>() {
        });
    }


    // login user code
    public Boolean loginUser() {
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equalsIgnoreCase(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashedPassword());
        }).findFirst();
        return foundUser.isPresent();
    }


    //Sign up user code
    public Boolean signUp(User user1) {
        try {
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        } catch (IOException ex) {
            return Boolean.FALSE;
        }
    }

    public void saveUserListToFile() throws IOException {
        File usersFile = new File(UserBookingService.USERS_PATH);

        objectMapper.writeValue(usersFile, userList);

        //Json -> object (user) -> Deserialise
        //Object (User) -> Json -> Serialise
    }

    public void fetchBookings() {
        user.printTickets();
    }

    public List<List<Integer>> fetchSeats(Train train){
        return train.getSeats();
    }


    // Cancel Booking
    public Boolean cancelBooking(String ticketId){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the ticket id to cancel");
        ticketId = sc.next();

        if (ticketId == null || ticketId.isEmpty()) {
            System.out.println("Ticket ID cannot be null or empty!!");
            return Boolean.FALSE;
        }

        String finalTicketId1 = ticketId;  //Because strings are immutable
        boolean removed = user.getTicketsBooked().removeIf(ticket -> ticket.getTicketId().equals(finalTicketId1));

        if (removed) {
            System.out.println("Ticket with ID " + ticketId + " has been canceled.");
            return Boolean.TRUE;
        }
        else{
            System.out.println("No ticket found with ID " + ticketId);
            return Boolean.FALSE;
        }

    }

    public List<Train> getTrains(String source, String destination) throws IOException {
        try {
            TrainService trainService = new TrainService();
            return trainService.searchTrains(source, destination);
        }catch(IOException ex){
                System.out.println("Error in fetching the trains from the file");
                return Collections.emptyList();
        }
    }

    public Boolean bookTrainSeat(Train train, int row, int seat) {
        try{
            TrainService trainService = new TrainService();
            List<List<Integer>> seats = train.getSeats();
            if (row >= 0 && row < seats.size() && seat >= 0 && seat < seats.get(row).size()) {
                if (seats.get(row).get(seat) == 0) {
                    seats.get(row).set(seat, 1);
                    train.setSeats(seats);
                    trainService.addTrain(train);
                    return true; // Booking successful
                } else {
                    return false; // Seat is already booked
                }
            } else {
                return false; // Invalid row or seat index
            }
        }catch (IOException ex){
            return Boolean.FALSE;
        }
    }
}