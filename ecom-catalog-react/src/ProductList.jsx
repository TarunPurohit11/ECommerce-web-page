const ProductList = ({ products }) => {
  return (
    <div className="row">
      {products.map(product => (
        <div className="col-lg-4 col-md-6 col-sm-12 mb-4" key={product.id}>
          <div className="card h-100 shadow-sm border-0">
            <img
              src={product.imageUrl || 'https://placehold.co/600x400?text=No+Image'}
              className="card-img-top"
              alt={product.name}
              style={{ objectFit: 'cover', height: '200px' }}
            />
            <div className="card-body">
              <h5 className="card-title fw-bold">{product.name}</h5>
              <p className="card-text text-muted" style={{ fontSize: '0.9rem' }}>
                {product.description}
              </p>
              <p className="card-text fs-5 text-primary">${product.price}</p>
            </div>
          </div>
        </div>
      ))}
    </div>
  );
};

export default ProductList;
