import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TrafficSystemGUI extends JFrame
        implements ActionListener {

    // ==============================
    // MAIN CONTROLLER
    // ==============================

    private TrafficController controller;

    // ==============================
    // INPUT FIELDS
    // ==============================

    private JTextField nameField;
    private JTextField vehicleNumberField;
    private JTextField locationField;
    private JTextField destinationField;

    private JComboBox<String> vehicleTypeBox;
    private JComboBox<String> priorityBox;

    // ==============================
    // OUTPUT
    // ==============================

    private JTextArea outputArea;

    // ==============================
    // TABLES
    // ==============================

    private DefaultTableModel priorityModel;
    private JTable priorityTable;

    private DefaultTableModel densityModel;
    private JTable densityTable;

    // ==============================
    // SIGNAL
    // ==============================

    private JComboBox<String> signalLocationBox;

    private JLabel currentSignalLabel;

    private JRadioButton redRadio;
    private JRadioButton yellowRadio;
    private JRadioButton greenRadio;

    // ==============================
    // BUTTONS
    // ==============================

    private JButton addVehicleButton;
    private JButton emergencyButton;
    private JButton approveButton;
    private JButton emergencySignalButton;

    private JButton densityButton;
    private JButton routeButton;
    private JButton rulesButton;

    private JButton priorityButton;
    private JButton crossingButton;
    private JButton policeButton;

    private JButton changeSignalButton;
    private JButton clearButton;

    // ==============================
    // COLORS
    // ==============================

    private final Color DARK =
            new Color(8, 25, 45);

    private final Color PANEL =
            new Color(10, 43, 75);

    private final Color BORDER =
            new Color(20, 100, 170);

    private final Color WHITE =
            Color.WHITE;

    // ==============================
    // CONSTRUCTOR
    // ==============================

    public TrafficSystemGUI() {

        controller = new TrafficController();

        setTitle(
                "Smart Traffic Management & Emergency Response System"
        );

        setSize(1400, 850);

        setMinimumSize(
                new Dimension(1100, 700)
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        createSampleData();

        createGUI();
    }

    // =========================================================
    // SAMPLE DATA
    // =========================================================

    private void createSampleData() {

        // Normal vehicle

        Vehicle vehicle =
                new Vehicle(
                        "V001",
                        "Karim",
                        "01722222222",
                        "CTG-1234",
                        "Car",
                        "GEC",
                        "Oxygen"
                );

        controller.addVehicle(vehicle);


        // Emergency vehicle 1

        EmergencyVehicle ambulance =
                new EmergencyVehicle(
                        "EV001",
                        "Tanvir Ahmed",
                        "01733333333",
                        "AMB-101",
                        "Ambulance",
                        "GEC",
                        "Hospital",
                        "Medical",
                        5
                );

        controller.addVehicle(ambulance);


        // Emergency vehicle 2

        EmergencyVehicle fireTruck =
                new EmergencyVehicle(
                        "EV002",
                        "Fire Service",
                        "01755555555",
                        "FIRE-202",
                        "Fire Truck",
                        "Shahbag",
                        "Agrabad",
                        "Fire",
                        4
                );

        controller.addVehicle(fireTruck);


        // Emergency vehicle 3

        EmergencyVehicle policeCar =
                new EmergencyVehicle(
                        "EV003",
                        "Police Control",
                        "01766666666",
                        "POL-303",
                        "Police Car",
                        "Kotwali",
                        "GEC",
                        "Police",
                        3
                );

        controller.addVehicle(policeCar);


        // Locations

        Location gec =
                new Location(
                        "L001",
                        "GEC",
                        78
                );

        Location shahbag =
                new Location(
                        "L002",
                        "Shahbag",
                        45
                );

        Location agrabad =
                new Location(
                        "L003",
                        "Agrabad",
                        23
                );

        Location kotwali =
                new Location(
                        "L004",
                        "Kotwali",
                        61
                );

        controller.addLocation(gec);
        controller.addLocation(shahbag);
        controller.addLocation(agrabad);
        controller.addLocation(kotwali);


        // Routes

        controller.addRoute(
                "GEC",
                "Shahbag"
        );

        controller.addRoute(
                "Shahbag",
                "Agrabad"
        );

        controller.addRoute(
                "Agrabad",
                "Hospital"
        );


        // Emergency request

        EmergencyRequest request =
                new EmergencyRequest(
                        "ER1",
                        "AMB-101",
                        "GEC",
                        "Hospital",
                        5
                );

        controller.addEmergencyRequest(request);
    }

    // =========================================================
    // CREATE GUI
    // =========================================================

    private void createGUI() {

        JPanel mainPanel =
                new JPanel(new BorderLayout(10, 10));

        mainPanel.setBackground(DARK);

        mainPanel.setBorder(
                new EmptyBorder(10, 10, 10, 10)
        );

        // ==============================
        // HEADER
        // ==============================

        mainPanel.add(
                createHeader(),
                BorderLayout.NORTH
        );


        // ==============================
        // CENTER
        // ==============================

        JPanel centerPanel =
                new JPanel(new BorderLayout(10, 10));

        centerPanel.setBackground(DARK);


        // LEFT SIDE

        centerPanel.add(
                createVehiclePanel(),
                BorderLayout.WEST
        );


        // MIDDLE

        centerPanel.add(
                createActionPanel(),
                BorderLayout.CENTER
        );


        // RIGHT SIDE

        centerPanel.add(
                createRightPanel(),
                BorderLayout.EAST
        );


        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );


        // ==============================
        // BOTTOM OUTPUT
        // ==============================

        mainPanel.add(
                createOutputPanel(),
                BorderLayout.SOUTH
        );


        setContentPane(mainPanel);


        // Initial display

        refreshPriorityTable();

        refreshDensityTable();

        showInitialMessage();
    }

    // =========================================================
    // HEADER
    // =========================================================

    private JPanel createHeader() {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );

        panel.setBackground(
                new Color(4, 20, 38)
        );

        panel.setBorder(
                BorderFactory.createLineBorder(
                        BORDER,
                        2
                )
        );

        JLabel title =
                new JLabel(
                        "SMART TRAFFIC MANAGEMENT & " +
                                "EMERGENCY RESPONSE SYSTEM",
                        SwingConstants.CENTER
                );

        title.setForeground(WHITE);

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        27
                )
        );

        JLabel subtitle =
                new JLabel(
                        "Safe Roads • Save Lives",
                        SwingConstants.CENTER
                );

        subtitle.setForeground(
                new Color(80, 255, 100)
        );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );


        JPanel textPanel =
                new JPanel(
                        new GridLayout(2, 1)
                );

        textPanel.setBackground(
                new Color(4, 20, 38)
        );

        textPanel.add(title);
        textPanel.add(subtitle);


        panel.add(
                textPanel,
                BorderLayout.CENTER
        );


        JLabel trafficIcon =
                new JLabel("🚦");

        trafficIcon.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        45
                )
        );

        trafficIcon.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        panel.add(
                trafficIcon,
                BorderLayout.WEST
        );


        JLabel policeIcon =
                new JLabel("👮");

        policeIcon.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        38
                )
        );

        policeIcon.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        panel.add(
                policeIcon,
                BorderLayout.EAST
        );


        return panel;
    }

    // =========================================================
    // VEHICLE INFORMATION PANEL
    // =========================================================

    private JPanel createVehiclePanel() {

        JPanel panel =
                createPanel(
                        "🚗  VEHICLE INFORMATION"
                );

        panel.setPreferredSize(
                new Dimension(310, 400)
        );


        JPanel form =
                new JPanel(
                        new GridBagLayout()
                );

        form.setBackground(PANEL);


        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(7, 7, 7, 7);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // NAME

        addFormLabel(
                form,
                "Name:",
                gbc,
                0
        );

        nameField =
                new JTextField();

        addComponent(
                form,
                nameField,
                gbc,
                1
        );


        // VEHICLE NUMBER

        addFormLabel(
                form,
                "Vehicle Number:",
                gbc,
                2
        );

        vehicleNumberField =
                new JTextField();

        addComponent(
                form,
                vehicleNumberField,
                gbc,
                3
        );


        // LOCATION

        addFormLabel(
                form,
                "Location:",
                gbc,
                4
        );

        locationField =
                new JTextField();

        addComponent(
                form,
                locationField,
                gbc,
                5
        );


        // DESTINATION

        addFormLabel(
                form,
                "Destination:",
                gbc,
                6
        );

        destinationField =
                new JTextField();

        addComponent(
                form,
                destinationField,
                gbc,
                7
        );


        // VEHICLE TYPE

        addFormLabel(
                form,
                "Vehicle Type:",
                gbc,
                8
        );

        vehicleTypeBox =
                new JComboBox<>(
                        new String[]{
                                "Car",
                                "Bus",
                                "Motorcycle",
                                "Ambulance",
                                "Fire Truck",
                                "Police Car"
                        }
                );

        addComponent(
                form,
                vehicleTypeBox,
                gbc,
                9
        );


        // PRIORITY

        addFormLabel(
                form,
                "Priority:",
                gbc,
                10
        );

        priorityBox =
                new JComboBox<>(
                        new String[]{
                                "1",
                                "2",
                                "3",
                                "4",
                                "5"
                        }
                );

        priorityBox.setSelectedItem("5");

        addComponent(
                form,
                priorityBox,
                gbc,
                11
        );


        panel.add(
                form,
                BorderLayout.CENTER
        );


        // BUTTONS

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(1, 2, 8, 8)
                );

        buttonPanel.setBackground(PANEL);


        addVehicleButton =
                createButton(
                        "➕ Add Vehicle"
                );

        clearButton =
                createButton(
                        "↻ Clear"
                );

        buttonPanel.add(
                addVehicleButton
        );

        buttonPanel.add(
                clearButton
        );


        panel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        return panel;
    }

    // =========================================================
    // ACTION PANEL
    // =========================================================

    private JPanel createActionPanel() {

        JPanel panel =
                createPanel(
                        "⚙  SYSTEM ACTIONS"
                );


        JPanel grid =
                new JPanel(
                        new GridLayout(4, 3, 10, 10)
                );

        grid.setBackground(PANEL);


        emergencyButton =
                createButton(
                        "🚑 Emergency\nRequest"
                );

        approveButton =
                createButton(
                        "👮 Approve\nEmergency"
                );

        emergencySignalButton =
                createButton(
                        "🚦 Emergency\nSignal"
                );

        densityButton =
                createButton(
                        "📊 Traffic\nDensity"
                );

        routeButton =
                createButton(
                        "🗺 Find Efficient\nRoute"
                );

        rulesButton =
                createButton(
                        "📋 Traffic\nRules"
                );

        priorityButton =
                createButton(
                        "⭐ Priority\nList"
                );

        crossingButton =
                createButton(
                        "🚶 Road Crossing\nRequest"
                );

        policeButton =
                createButton(
                        "👮 Police\nControl"
                );


        grid.add(emergencyButton);
        grid.add(approveButton);
        grid.add(emergencySignalButton);

        grid.add(densityButton);
        grid.add(routeButton);
        grid.add(rulesButton);

        grid.add(priorityButton);
        grid.add(crossingButton);
        grid.add(policeButton);


        JPanel signalButtonPanel =
                new JPanel(
                        new BorderLayout()
                );

        signalButtonPanel.setBackground(PANEL);


        JButton signalControlButton =
                createButton(
                        "🚦  TRAFFIC SIGNAL CONTROL"
                );

        signalControlButton.addActionListener(
                e -> {

                    JOptionPane.showMessageDialog(
                            this,
                            "Use the Traffic Signal Control panel " +
                                    "on the right side.",
                            "Traffic Signal Control",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
        );


        signalButtonPanel.add(
                signalControlButton,
                BorderLayout.CENTER
        );


        panel.add(
                grid,
                BorderLayout.CENTER
        );

        panel.add(
                signalButtonPanel,
                BorderLayout.SOUTH
        );


        return panel;
    }

    // =========================================================
    // RIGHT PANEL
    // =========================================================

    private JPanel createRightPanel() {

        JPanel panel =
                new JPanel(
                        new GridLayout(2, 1, 8, 8)
                );

        panel.setBackground(DARK);

        panel.setPreferredSize(
                new Dimension(420, 500)
        );


        panel.add(
                createPriorityPanel()
        );


        panel.add(
                createSignalPanel()
        );


        return panel;
    }

    // =========================================================
    // PRIORITY PANEL
    // =========================================================

    private JPanel createPriorityPanel() {

        JPanel panel =
                createPanel(
                        "⭐  EMERGENCY PRIORITY LIST"
                );


        String[] columns = {
                "#",
                "Vehicle No",
                "Type",
                "Priority",
                "Status"
        };


        priorityModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };


        priorityTable =
                new JTable(priorityModel);

        styleTable(priorityTable);


        JScrollPane scrollPane =
                new JScrollPane(
                        priorityTable
                );

        panel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        return panel;
    }

    // =========================================================
    // SIGNAL PANEL
    // =========================================================

    private JPanel createSignalPanel() {

        JPanel panel =
                createPanel(
                        "🚦  TRAFFIC SIGNAL CONTROL"
                );


        JPanel content =
                new JPanel(
                        new GridBagLayout()
                );

        content.setBackground(PANEL);


        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(5, 5, 5, 5);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // LOCATION

        JLabel locationLabel =
                new JLabel(
                        "Select Location:"
                );

        locationLabel.setForeground(WHITE);

        signalLocationBox =
                new JComboBox<>(
                        new String[]{
                                "GEC Junction",
                                "Shahbag Junction",
                                "Agrabad Junction",
                                "Kotwali Junction"
                        }
                );


        gbc.gridx = 0;
        gbc.gridy = 0;

        content.add(
                locationLabel,
                gbc
        );


        gbc.gridx = 1;

        content.add(
                signalLocationBox,
                gbc
        );


        // CURRENT SIGNAL

        JLabel currentLabel =
                new JLabel(
                        "Current Signal:"
                );

        currentLabel.setForeground(WHITE);


        gbc.gridx = 0;
        gbc.gridy = 1;

        content.add(
                currentLabel,
                gbc
        );


        currentSignalLabel =
                new JLabel(
                        "●  RED",
                        SwingConstants.CENTER
                );

        currentSignalLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        currentSignalLabel.setForeground(
                Color.RED
        );


        gbc.gridx = 1;

        content.add(
                currentSignalLabel,
                gbc
        );


        // RADIO BUTTONS

        JLabel changeLabel =
                new JLabel(
                        "Change Signal To:"
                );

        changeLabel.setForeground(WHITE);


        gbc.gridx = 0;
        gbc.gridy = 2;

        content.add(
                changeLabel,
                gbc
        );


        JPanel radioPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT
                        )
                );

        radioPanel.setBackground(PANEL);


        redRadio =
                new JRadioButton("RED");

        yellowRadio =
                new JRadioButton("YELLOW");

        greenRadio =
                new JRadioButton("GREEN");


        redRadio.setForeground(Color.RED);
        yellowRadio.setForeground(Color.YELLOW);
        greenRadio.setForeground(Color.GREEN);


        redRadio.setBackground(PANEL);
        yellowRadio.setBackground(PANEL);
        greenRadio.setBackground(PANEL);


        ButtonGroup group =
                new ButtonGroup();

        group.add(redRadio);
        group.add(yellowRadio);
        group.add(greenRadio);


        greenRadio.setSelected(true);


        radioPanel.add(redRadio);
        radioPanel.add(yellowRadio);
        radioPanel.add(greenRadio);


        gbc.gridx = 1;

        content.add(
                radioPanel,
                gbc
        );


        // CHANGE BUTTON

        changeSignalButton =
                createButton(
                        "↻  Change Signal"
                );


        gbc.gridx = 0;
        gbc.gridy = 3;

        gbc.gridwidth = 2;


        content.add(
                changeSignalButton,
                gbc
        );


        panel.add(
                content,
                BorderLayout.CENTER
        );


        return panel;
    }

    // =========================================================
    // OUTPUT PANEL
    // =========================================================

    private JPanel createOutputPanel() {

        JPanel panel =
                createPanel(
                        "💬  SYSTEM OUTPUT / STATUS"
                );


        panel.setPreferredSize(
                new Dimension(0, 200)
        );


        outputArea =
                new JTextArea();

        outputArea.setEditable(false);

        outputArea.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        14
                )
        );

        outputArea.setBackground(
                new Color(3, 18, 32)
        );

        outputArea.setForeground(
                new Color(210, 255, 210)
        );

        outputArea.setBorder(
                new EmptyBorder(
                        8, 8, 8, 8
                )
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        outputArea
                );


        panel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        return panel;
    }

    // =========================================================
    // BUTTON ACTION LISTENER
    // =========================================================

    @Override
    public void actionPerformed(
            ActionEvent e) {

        try {

            Object source =
                    e.getSource();


            if (source ==
                    addVehicleButton) {

                addVehicle();


            } else if (source ==
                    clearButton) {

                clearFields();


            } else if (source ==
                    emergencyButton) {

                createEmergency();


            } else if (source ==
                    approveButton) {

                approveEmergency();


            } else if (source ==
                    emergencySignalButton) {

                activateEmergencySignal();


            } else if (source ==
                    densityButton) {

                showDensity();


            } else if (source ==
                    routeButton) {

                findRoute();


            } else if (source ==
                    rulesButton) {

                showRules();


            } else if (source ==
                    priorityButton) {

                showPriority();


            } else if (source ==
                    crossingButton) {

                createCrossingRequest();


            } else if (source ==
                    policeButton) {

                policeControl();


            } else if (source ==
                    changeSignalButton) {

                changeSignal();
            }


        } catch (
                EmergencyRequestException ex) {

            showError(
                    ex.getMessage()
            );


        } catch (
                InvalidRouteException ex) {

            showError(
                    ex.getMessage()
            );


        } catch (
                Exception ex) {

            showError(
                    ex.getMessage()
            );
        }
    }

    // =========================================================
    // ADD VEHICLE
    // =========================================================

    private void addVehicle() {

        String name =
                nameField.getText().trim();

        String number =
                vehicleNumberField
                        .getText()
                        .trim();

        String location =
                locationField
                        .getText()
                        .trim();

        String destination =
                destinationField
                        .getText()
                        .trim();

        String type =
                (String)
                        vehicleTypeBox
                                .getSelectedItem();


        if (name.isEmpty() ||
                number.isEmpty() ||
                location.isEmpty()) {

            showError(
                    "Name, Vehicle Number and Location are required."
            );

            return;
        }


        int priority =
                Integer.parseInt(
                        (String)
                                priorityBox.getSelectedItem()
                );


        // Emergency Vehicle

        if (type.equals("Ambulance") ||
                type.equals("Fire Truck") ||
                type.equals("Police Car")) {

            EmergencyVehicle vehicle =
                    new EmergencyVehicle(

                            "EV" +
                                    (controller
                                            .getVehicles()
                                            .size() + 1),

                            name,

                            "01700000000",

                            number,

                            type,

                            location,

                            destination,

                            type,

                            priority
                    );


            controller.addVehicle(
                    vehicle
            );


            appendOutput(
                    "Vehicle Added Successfully!",
                    "Vehicle Number : " + number,
                    "Vehicle Type   : " + type,
                    "Current Location : " + location,
                    "Destination    : " + destination,
                    "Priority       : " + priority
            );


        } else {

            Vehicle vehicle =
                    new Vehicle(

                            "V" +
                                    (controller
                                            .getVehicles()
                                            .size() + 1),

                            name,

                            "01700000000",

                            number,

                            type,

                            location,

                            destination
                    );


            controller.addVehicle(
                    vehicle
            );


            appendOutput(
                    "Vehicle Added Successfully!",
                    "Vehicle Number : " + number,
                    "Vehicle Type   : " + type,
                    "Current Location : " + location,
                    "Destination    : " + destination
            );
        }


        refreshPriorityTable();
    }

    // =========================================================
    // CREATE EMERGENCY
    // =========================================================

    private void createEmergency()
            throws EmergencyRequestException {

        String number =
                vehicleNumberField
                        .getText()
                        .trim();

        String location =
                locationField
                        .getText()
                        .trim();

        String destination =
                destinationField
                        .getText()
                        .trim();


        if (number.isEmpty() ||
                location.isEmpty() ||
                destination.isEmpty()) {

            throw new EmergencyRequestException(
                    "Vehicle number, location and destination are required."
            );
        }


        int priority =
                Integer.parseInt(
                        (String)
                                priorityBox.getSelectedItem()
                );


        String requestId =
                "ER" +
                        (controller
                                .getEmergencyRequests()
                                .size() + 1);


        EmergencyRequest request =
                new EmergencyRequest(
                        requestId,
                        number,
                        location,
                        destination,
                        priority
                );


        controller.addEmergencyRequest(
                request
        );


        appendOutput(
                "Emergency Request Created!",
                "Request ID   : " + requestId,
                "Vehicle      : " + number,
                "Location     : " + location,
                "Destination  : " + destination,
                "Priority     : " + priority,
                "Status       : PENDING"
        );
    }

    // =========================================================
    // APPROVE EMERGENCY
    // =========================================================

    private void approveEmergency()
            throws EmergencyRequestException {

        ArrayList<EmergencyRequest>
                requests =
                controller
                        .getEmergencyRequests();


        if (requests.isEmpty()) {

            throw new EmergencyRequestException(
                    "No emergency request available."
            );
        }


        EmergencyRequest request =
                requests.get(
                        requests.size() - 1
                );


        controller.approveEmergency(
                request.getRequestId()
        );


        appendOutput(
                "Emergency Request Approved!",
                "Request ID : "
                        + request.getRequestId(),
                "Vehicle    : "
                        + request.getVehicleId(),
                "Status     : APPROVED",
                "Emergency vehicle now has priority."
        );
    }

    // =========================================================
    // EMERGENCY SIGNAL
    // =========================================================

    private void activateEmergencySignal() {

        EmergencyVehicle vehicle =
                controller
                        .getNextEmergencyVehicle();


        if (vehicle == null) {

            showError(
                    "No emergency vehicle available."
            );

            return;
        }


        EmergencySignal signal =
                new EmergencySignal(
                        "ES001",
                        "GEC Junction",
                        78
                );


        signal.activateEmergency();


        currentSignalLabel.setText(
                "●  GREEN"
        );

        currentSignalLabel.setForeground(
                Color.GREEN
        );


        greenRadio.setSelected(true);


        appendOutput(
                "Emergency Signal Activated!",
                "Emergency Vehicle : "
                        + vehicle.getVehicleNumber(),
                "Priority : "
                        + vehicle.getPriority(),
                "Location : "
                        + vehicle.getLocation(),
                "Traffic Signal : GREEN",
                "Emergency vehicle has priority."
        );
    }

    // =========================================================
    // TRAFFIC DENSITY
    // =========================================================

    private void showDensity() {

        refreshDensityTable();


        appendOutput(
                "Traffic Density Updated!",
                "GEC      : 78 vehicles → HIGH",
                "Shahbag  : 45 vehicles → MEDIUM",
                "Agrabad  : 23 vehicles → LOW",
                "Kotwali  : 61 vehicles → MEDIUM/HIGH"
        );
    }

    // =========================================================
    // FIND ROUTE
    // =========================================================

    private void findRoute()
            throws InvalidRouteException {

        String location =
                locationField
                        .getText()
                        .trim();


        if (location.isEmpty()) {

            location = "GEC";
        }


        String route =
                controller.findEfficientRoute(
                        location
                );


        appendOutput(
                "Efficient Route Found!",
                location
                        + " → "
                        + route
        );
    }

    // =========================================================
    // TRAFFIC RULES
    // =========================================================

    private void showRules() {

        TrafficRule rules =
                new TrafficRule();


        appendOutput(
                "===== TRAFFIC RULES =====",
                "RED    → STOP",
                "YELLOW → SLOW DOWN",
                "GREEN  → GO",
                "Emergency vehicles get priority.",
                "Pedestrians must cross at approved locations."
        );
    }

    // =========================================================
    // PRIORITY
    // =========================================================

    private void showPriority() {

        refreshPriorityTable();


        appendOutput(
                "===== EMERGENCY PRIORITY LIST =====",
                "Highest priority emergency vehicle is processed first.",
                "Priority Queue is being used."
        );
    }

    // =========================================================
    // CROSSING REQUEST
    // =========================================================

    private void createCrossingRequest() {

        String location =
                locationField
                        .getText()
                        .trim();


        if (location.isEmpty()) {

            location = "GEC";
        }


        String peopleText =
                JOptionPane.showInputDialog(
                        this,
                        "Enter number of pedestrians:",
                        "Road Crossing Request",
                        JOptionPane.QUESTION_MESSAGE
                );


        if (peopleText == null) {
            return;
        }


        int people =
                Integer.parseInt(
                        peopleText
                );


        RoadCrossingRequest request =
                new RoadCrossingRequest(
                        "RC001",
                        location,
                        people
                );


        request.approve();


        appendOutput(
                "Road Crossing Request Created!",
                "Request ID : RC001",
                "Location   : " + location,
                "People     : " + people,
                "Status     : APPROVED"
        );
    }

    // =========================================================
    // POLICE CONTROL
    // =========================================================

    private void policeControl() {

        Police police =
                new Police(
                        "PO001",
                        "Officer Rahman",
                        "01744444444",
                        "POL-101",
                        "GEC Junction",
                        true
                );


        police.approveEmergency();


        appendOutput(
                "===== POLICE CONTROL =====",
                "Officer : " + police.getName(),
                "Police ID : " + police.getPoliceId(),
                "Assigned Location : "
                        + police.getAssignedLocation(),
                "Duty Status : ON DUTY",
                "Emergency approval authority active."
        );
    }

    // =========================================================
    // CHANGE SIGNAL
    // =========================================================

    private void changeSignal() {

        String newState;


        if (redRadio.isSelected()) {

            newState = "RED";

        } else if (
                yellowRadio.isSelected()) {

            newState = "YELLOW";

        } else {

            newState = "GREEN";
        }


        currentSignalLabel.setText(
                "●  " + newState
        );


        if (newState.equals("RED")) {

            currentSignalLabel.setForeground(
                    Color.RED
            );

        } else if (
                newState.equals("YELLOW")) {

            currentSignalLabel.setForeground(
                    Color.YELLOW
            );

        } else {

            currentSignalLabel.setForeground(
                    Color.GREEN
            );
        }


        appendOutput(
                "Traffic Signal Changed!",
                "Location : "
                        + signalLocationBox
                        .getSelectedItem(),
                "New Signal : "
                        + newState
        );
    }

    // =========================================================
    // REFRESH PRIORITY TABLE
    // =========================================================

    private void refreshPriorityTable() {

        if (priorityModel == null) {
            return;
        }


        priorityModel.setRowCount(0);


        ArrayList<Vehicle> vehicles =
                controller.getVehicles();


        int count = 1;


        for (Vehicle vehicle : vehicles) {

            if (
                    vehicle instanceof
                            EmergencyVehicle
            ) {

                EmergencyVehicle ev =
                        (EmergencyVehicle) vehicle;


                String status =
                        "PENDING";


                // Check requests

                for (
                        EmergencyRequest request :
                        controller
                                .getEmergencyRequests()
                ) {

                    if (
                            request
                                    .getVehicleId()
                                    .equals(
                                            ev.getVehicleNumber()
                                    )
                    ) {

                        status =
                                request.getStatus();

                        break;
                    }
                }


                priorityModel.addRow(
                        new Object[]{
                                count++,
                                ev.getVehicleNumber(),
                                ev.getVehicleType(),
                                ev.getPriority(),
                                status
                        }
                );
            }
        }
    }

    // =========================================================
    // REFRESH DENSITY TABLE
    // =========================================================

    private void refreshDensityTable() {

        if (densityModel == null) {
            return;
        }


        densityModel.setRowCount(0);


        String[] locations = {
                "GEC",
                "Shahbag",
                "Agrabad",
                "Kotwali"
        };


        for (String name : locations) {

            Location location =
                    controller.findLocation(
                            name
                    );


            if (location != null) {

                densityModel.addRow(
                        new Object[]{
                                location.getLocation(),
                                location.getVehicleCount(),
                                location.getTrafficDensity()
                        }
                );
            }
        }
    }

    // =========================================================
    // OUTPUT
    // =========================================================

    private void appendOutput(
            String... messages) {

        String time =
                new java.text.SimpleDateFormat(
                        "HH:mm:ss"
                ).format(
                        new java.util.Date()
                );


        outputArea.append(
                "\n[" + time + "] "
        );


        if (messages.length > 0) {

            outputArea.append(
                    messages[0] + "\n"
            );


            for (
                    int i = 1;
                    i < messages.length;
                    i++
            ) {

                outputArea.append(
                        "    "
                                + messages[i]
                                + "\n"
                );
            }
        }


        outputArea.append(
                "------------------------------------------------\n"
        );


        outputArea.setCaretPosition(
                outputArea.getDocument()
                        .getLength()
        );
    }

    // =========================================================
    // INITIAL MESSAGE
    // =========================================================

    private void showInitialMessage() {

        appendOutput(
                "SYSTEM INITIALIZED SUCCESSFULLY!",
                "Traffic Controller : ONLINE",
                "Emergency Response : READY",
                "Traffic Signal     : ACTIVE",
                "Priority Queue      : READY",
                "Road Map            : READY"
        );
    }

    // =========================================================
    // CLEAR
    // =========================================================

    private void clearFields() {

        nameField.setText("");

        vehicleNumberField.setText("");

        locationField.setText("");

        destinationField.setText("");

        vehicleTypeBox.setSelectedIndex(0);

        priorityBox.setSelectedItem("5");


        appendOutput(
                "Input fields cleared."
        );
    }

    // =========================================================
    // ERROR
    // =========================================================

    private void showError(
            String message) {

        if (message == null) {
            message = "Unknown error.";
        }


        JOptionPane.showMessageDialog(
                this,
                message,
                "System Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    // =========================================================
    // PANEL CREATOR
    // =========================================================

    private JPanel createPanel(
            String title) {

        JPanel panel =
                new JPanel(
                        new BorderLayout(8, 8)
                );


        panel.setBackground(PANEL);


        panel.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER,
                                1
                        ),

                        BorderFactory.createCompoundBorder(

                                BorderFactory.createTitledBorder(
                                        BorderFactory.createLineBorder(
                                                BORDER
                                        ),
                                        title
                                ),

                                new EmptyBorder(
                                        5, 5, 5, 5
                                )
                        )
                )
        );


        return panel;
    }

    // =========================================================
    // FORM LABEL
    // =========================================================

    private void addFormLabel(
            JPanel panel,
            String text,
            GridBagConstraints gbc,
            int row) {

        JLabel label =
                new JLabel(text);

        label.setForeground(WHITE);

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );


        gbc.gridx = 0;

        gbc.gridy = row;

        gbc.gridwidth = 2;


        panel.add(
                label,
                gbc
        );
    }

    // =========================================================
    // COMPONENT
    // =========================================================

    private void addComponent(
            JPanel panel,
            JComponent component,
            GridBagConstraints gbc,
            int row) {

        gbc.gridx = 0;

        gbc.gridy = row;

        gbc.gridwidth = 2;

        panel.add(
                component,
                gbc
        );
    }

    // =========================================================
    // BUTTON
    // =========================================================

    private JButton createButton(
            String text) {

        JButton button =
                new JButton(text);


        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );


        button.setForeground(
                Color.WHITE
        );


        button.setBackground(
                new Color(20, 85, 145)
        );


        button.setFocusPainted(false);


        button.setBorder(
                BorderFactory.createLineBorder(
                        new Color(40, 140, 220)
                )
        );


        button.addActionListener(this);


        return button;
    }

    // =========================================================
    // TABLE STYLE
    // =========================================================

    private void styleTable(
            JTable table) {

        table.setBackground(
                new Color(4, 27, 47)
        );

        table.setForeground(
                Color.WHITE
        );

        table.setGridColor(
                new Color(50, 100, 140)
        );

        table.setRowHeight(30);

        table.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );


        table.getTableHeader()
                .setBackground(
                        new Color(7, 60, 105)
                );

        table.getTableHeader()
                .setForeground(
                        Color.WHITE
                );

        table.getTableHeader()
                .setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                13
                        )
                );
    }

    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(
            String[] args) {

        SwingUtilities.invokeLater(
                () -> {

                    TrafficSystemGUI gui =
                            new TrafficSystemGUI();

                    gui.setVisible(true);
                }
        );
    }
}