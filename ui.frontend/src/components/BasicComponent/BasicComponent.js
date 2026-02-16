import React from 'react';
import { MapTo } from '@adobe/aem-react-editable-components';

const BasicComponent = (props) => {
  return (
    <div style={{border: "2px solid blue", padding: "20px"}}>
      <h2>{props.title || "Default Title"}</h2>
      
      <img src={props.path || "https://via.placeholder.com/150"} alt="Placeholder" />
    </div>
  );
};

export default MapTo("myspa/components/basic")(BasicComponent);