import { useEffect, useState } from 'react';
import './App.css';
import ProductList from './ProductList';
import CategoryFilter from './CategoryFilter';

function App() {
  const [products, setProducts] = useState([]);
  const [categories, setCategories] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState(null);
  const [searchTerm, setSearchTerm] = useState('');
  const [sortOrder, setSortOrder] = useState('asc');

  useEffect(() => {
    fetch('http://localhost:8080/api/products')
      .then(response => response.json())
      .then(data => setProducts(data));

    fetch('http://localhost:8080/api/categories')
      .then(response => response.json())
      .then(data => setCategories(data));
  }, []);

  const handleSearchChange = (event) => {
    setSearchTerm(event.target.value);
  };

  const handleSortChange = (event) => {
    setSortOrder(event.target.value);
  };

  const handleCategorySelect = (categoryId) => {
    setSelectedCategory(categoryId ? Number(categoryId) : null);
  };

  const filteredProducts = products
    .filter(product =>
      (selectedCategory === 'All' || !selectedCategory || product.category.id === selectedCategory) &&
      product.name.toLowerCase().includes(searchTerm.toLowerCase())
    )
    .sort((a, b) => {
      return sortOrder === 'asc' ? a.price - b.price : b.price - a.price;
    });

  return (
    <div className="container py-4">
      <h1 className="text-center mb-4 text-primary">Product Catalog</h1>

      <div className="row g-3 align-items-center mb-4">
        <div className="col-md-4 col-sm-12">
          <label className="form-label fw-bold">Filter by Category</label>
          <CategoryFilter categories={categories} onSelect={handleCategorySelect} />
        </div>

        <div className="col-md-5 col-sm-12">
          <label className="form-label fw-bold">Search Products</label>
          <input
            type="text"
            className="form-control"
            placeholder="Search for Products"
            value={searchTerm}
            onChange={handleSearchChange}
          />
        </div>

        <div className="col-md-3 col-sm-12">
          <label className="form-label fw-bold">Sort By Price</label>
          <select className="form-select" value={sortOrder} onChange={handleSortChange}>
            <option value="asc">Low to High</option>
            <option value="desc">High to Low</option>
          </select>
        </div>
      </div>

      <div>
        {filteredProducts.length ? (
          <>
            <p className="text-muted">Showing {filteredProducts.length} product(s)</p>
            <ProductList products={filteredProducts} />
          </>
        ) : (
          <p className="text-danger">No products found.</p>
        )}
      </div>
    </div>
  );
}

export default App;
