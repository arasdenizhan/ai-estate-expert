package emlakjet

type ListSchema struct {
	Graph []RealEstateListing `json:"@graph"`
}

type RealEstateListing struct {
	Name               string          `json:"name"`
	URL                string          `json:"url"`
	Offers             Offer           `json:"offers"`
	AdditionalProperty []PropertyValue `json:"additionalProperty"`
}

type Offer struct {
	Price int `json:"price"`
}

type PropertyValue struct {
	Name  string `json:"name"`
	Value string `json:"value"`
}

type DetailSchema struct {
	Graph []ProductItem `json:"@graph"`
}

type ProductItem struct {
	Type        string `json:"@type"`
	Description string `json:"description"`
}
