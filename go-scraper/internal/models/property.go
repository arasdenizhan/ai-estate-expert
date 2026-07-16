package models

type Property struct {
	Title       string `json:"title"`
	URL         string `json:"url"`
	Price       int    `json:"price"`
	Location    string `json:"location"`
	RoomCount   string `json:"roomCount"`
	SquareMeter string `json:"squareMeter"`
	Description string `json:"description"`
}
