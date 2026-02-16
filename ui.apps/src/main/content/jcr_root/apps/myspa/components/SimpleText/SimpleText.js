import React from "react";
import { MapTo } from "@adobe/aem-react-editable-components";

const SimpleText = (props) => {
  const { title, description } = props;

  if (!title && !description) {
    return null;
  }

  return (
    <div className="simple-text">
      {title && <h2>{title}</h2>}
      {description && <p>{description}</p>}
    </div>
  );
};

export default SimpleText;

MapTo("wknd-spa-react/components/simpletext")(SimpleText);
