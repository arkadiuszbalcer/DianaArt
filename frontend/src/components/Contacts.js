import React, { Component } from "react";
import AddContacts from './AddContacts';
import SingleContact from './SingleContact';

export default class Contacts extends Component {
    constructor(props) {
        super(props);
        this.state = {
            contacts: [], // <- MUSI być zainicjalizowane
        };
    }

    componentDidMount() {
        fetch("http://localhost:8080/api/contacts")
            .then(response => response.json()) // <- poprawiona literówka
            .then(data => this.setState({ contacts: data }))
            .catch(error => console.error("Błąd ładowania kontaktów:", error));
    }

    render() {
        return (
            <div>
                <div className="row">
                    <AddContacts />
                </div>
                <div className="row">
                    {this.state.contacts.map((item) => (
                        <SingleContact key={item.id} item={item} />
                    ))}
                </div>
            </div>
        );
    }
}
