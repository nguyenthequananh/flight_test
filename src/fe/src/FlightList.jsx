import { useState } from "react";
import axios from "axios";
import {
    TextField,
    Button,
    Table,
    TableHead,
    TableRow,
    TableCell,
    TableBody,
    Stack
} from "@mui/material";

function FlightList() {
    const [from, setFrom] = useState("");
    const [to, setTo] = useState("");
    const [data, setData] = useState([]);

    const searchWebClient = async () => {
        const res = await axios.get(
            "http://localhost:8080/api/flights/search-webclient",
            { params: { from, to } }
        );
        setData(res.data);
    };

    const searchRestTemplate = async () => {
        const res = await axios.get(
            "http://localhost:8080/api/flights/search-restemplate",
            { params: { from, to } }
        );
        setData(res.data);
    };

    return (
        <>
            <Stack direction="row" spacing={2} mb={2}>
                <TextField
                    type="date"
                    label="From"
                    InputLabelProps={{ shrink: true }}
                    onChange={e => setFrom(e.target.value)}
                />
                <TextField
                    type="date"
                    label="To"
                    InputLabelProps={{ shrink: true }}
                    onChange={e => setTo(e.target.value)}
                />

                <Button variant="contained" onClick={searchWebClient}>
                    Search (WebClient)
                </Button>

                <Button
                    variant="outlined"
                    color="secondary"
                    onClick={searchRestTemplate}
                >
                    Search (RestTemplate)
                </Button>
            </Stack>

            <Table>
                <TableHead>
                    <TableRow>
                        <TableCell>Flight</TableCell>
                        <TableCell>From</TableCell>
                        <TableCell>To</TableCell>
                        <TableCell>Departure</TableCell>
                        <TableCell>Price</TableCell>
                    </TableRow>
                </TableHead>
                <TableBody>
                    {data.map(f => (
                        <TableRow key={f.flightCode}>
                            <TableCell>{f.flightCode}</TableCell>
                            <TableCell>{f.fromAirport}</TableCell>
                            <TableCell>{f.toAirport}</TableCell>
                            <TableCell>{f.departureTime}</TableCell>
                            <TableCell>{f.price}</TableCell>
                        </TableRow>
                    ))}
                </TableBody>
            </Table>
        </>
    );
}

export default FlightList;
